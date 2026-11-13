# 11. Observability and Production Operations

## 1. Why observability matters

Observability is the ability to understand a system's internal state from the signals it emits. Monitoring tells a team that a known condition has occurred; observability helps investigate unfamiliar behavior by connecting evidence across services.

For a banking or fintech platform, a successful HTTP response does not necessarily mean a payment has settled. Production operations must expose the complete business and technical journey: request acceptance, validation, authorization, ledger posting, external processing, settlement, and customer notification.

### Learning outcomes

By completing this section, you should be able to:

- Design logging, metrics, and distributed tracing for microservices.
- Define meaningful SLIs, SLOs, SLAs, and error budgets.
- Build actionable dashboards and alerts.
- Trace a transaction across synchronous and asynchronous boundaries.
- Lead incident response and blameless post-incident reviews.
- Define observability and operational-readiness requirements for Java/Spring Boot services on OpenShift/Kubernetes.

---

## 2. The three pillars

| Signal | Answers | Typical examples |
|---|---|---|
| Logs | What happened? | Validation failure, authorization denial, dependency timeout |
| Metrics | How much / how often / how long? | Request rate, error ratio, p95 latency, JVM heap |
| Traces | Where did time go across components? | API Gateway → Payment Service → Kafka → Ledger |

Use all three together. A metric can identify a latency spike, a trace can locate the slow dependency, and logs can explain the failure for a specific request.

### 2.1 Correlation and trace identifiers

- A **trace ID** identifies a distributed operation.
- A **span ID** identifies one operation within that trace.
- A **correlation ID** is an application-level identifier used to connect related events. It may be propagated independently of tracing.
- A **business transaction ID** identifies the payment or transfer in the domain. It is not a substitute for trace context.

Propagate trace context across HTTP and messaging boundaries. W3C Trace Context commonly uses `traceparent` and optional `tracestate` headers. For Kafka, carry trace context in message headers and create producer/consumer spans. Do not assume an HTTP thread context automatically crosses an asynchronous boundary.

Never use customer account numbers, card numbers, email addresses, or payment IDs as metric labels: high-cardinality labels can damage monitoring systems and expose sensitive data. Use approved, access-controlled trace/log attributes only where justified.

---

## 3. Structured logging

Prefer structured JSON logs over unstructured text. A useful event can include:

```json
{
  "timestamp": "2026-11-07T10:15:30.123Z",
  "level": "ERROR",
  "service": "payment-service",
  "environment": "production",
  "traceId": "4bf92f3577b34da6a3ce929d0e0e4736",
  "spanId": "00f067aa0ba902b7",
  "correlationId": "corr-opaque-value",
  "event": "ledger_posting_timeout",
  "dependency": "ledger-service",
  "durationMs": 2000,
  "outcome": "UNKNOWN"
}
```

This is an illustrative schema, not a mandatory standard. Align field names and retention with the organization's logging platform and policy.

### Logging practices

- Use consistent timestamps (UTC), service names, environment, severity, and event names.
- Log state transitions and actionable failures, not every internal detail.
- Use `DEBUG` for temporary diagnostics, `INFO` for meaningful lifecycle events, `WARN` for unexpected but handled conditions, and `ERROR` for failures requiring attention. Define team conventions.
- Include exception type and stack trace where useful, but avoid logging secrets or entire request/response bodies.
- Mask or omit PAN, CVV, credentials, access tokens, session cookies, private keys, and unnecessary personal data.
- Keep security/audit records distinct from application diagnostic logs. Audit records need controlled access, integrity, retention, and review processes.
- Avoid duplicate logging at every layer; log at the layer that has enough context to explain the event.
- Ensure log ingestion failure does not block critical transaction processing unless policy explicitly requires fail-closed behavior.

### Example: safe payment event

Log an opaque internal reference and outcome code. Do not log raw card details, authorization headers, account credentials, or full payloads.

---

## 4. Metrics: RED and USE

### 4.1 RED for request-driven services

- **Rate:** requests per second.
- **Errors:** failed requests / total requests, classified by meaningful error category.
- **Duration:** latency distribution, especially p50, p95, and p99.

Track metrics by bounded dimensions such as service, route template, region, and response class. Avoid raw URL paths containing IDs.

### 4.2 USE for infrastructure and resources

- **Utilization:** how busy a resource is.
- **Saturation:** queued or waiting work.
- **Errors:** resource-level failures.

Apply USE to CPU, memory, disk, network, thread pools, database connection pools, and message consumers.

### 4.3 Java and platform metrics

| Layer | Useful metrics |
|---|---|
| JVM | Heap/non-heap usage, allocation rate, GC pause duration/frequency, live threads, CPU |
| Spring Boot | Request rate, error ratio, latency, active requests, health state |
| Database | Pool active/idle/pending, acquisition time, query latency, locks, deadlocks |
| Kafka | Consumer lag, records in/out, produce/fetch errors, rebalance count, request latency |
| Redis | Command latency, memory, evictions, hit ratio, rejected connections |
| OpenShift/Kubernetes | Pod restarts, readiness, CPU throttling, memory working set, HPA replicas, pending pods |
| External dependencies | Timeout rate, error rate, latency, circuit-breaker state |

A healthy average can hide tail-latency problems. Review percentiles and distributions, not only averages.

---

## 5. Distributed tracing and OpenTelemetry

OpenTelemetry (OTel) provides vendor-neutral APIs, SDKs, semantic conventions, and collection components for traces, metrics, and logs.

A typical architecture:

```text
Client
  |
API Gateway
  |  trace context
Payment Service (Spring Boot)
  |---------------------> Risk Service
  |
  +---- Kafka producer --> Kafka topic --> Ledger consumer
                                      |
                                      +--> Ledger database
  |
OTel SDK / agent
  |
OTel Collector
  +--> Metrics backend
  +--> Trace backend
  +--> Log pipeline
```

### Instrumentation design

1. Instrument inbound HTTP requests and outbound HTTP/database calls.
2. Propagate context through service-to-service HTTP calls.
3. Inject/extract trace context in Kafka headers.
4. Create spans around meaningful business operations, not every trivial method.
5. Add bounded, non-sensitive attributes such as service operation, payment type, and result category where policy permits.
6. Configure sampling deliberately. Head sampling is simple; tail sampling can retain traces matching error or latency criteria but requires collector capacity and careful design.
7. Set exporter timeouts, queue limits, retry behavior, and memory limits. Telemetry must not create an outage in the application.
8. Validate that traces join across gateways, services, and asynchronous consumers.

### Trace interpretation

A trace is not necessarily a single uninterrupted timeline for a business process. Asynchronous work may occur later, retries may create additional spans, and long-running settlement workflows may need durable business-process state in addition to tracing.

---

## 6. SLIs, SLOs, SLAs, and error budgets

- **SLI (Service Level Indicator):** a measured signal, such as the proportion of eligible requests completed successfully within a latency threshold.
- **SLO (Service Level Objective):** an internal reliability target for an SLI over a defined window.
- **SLA (Service Level Agreement):** an external commitment, often with contractual consequences.
- **Error budget:** the permitted unreliability implied by an SLO.

### Example

Illustrative objective: 99.9% of eligible payment API requests complete successfully within 500 ms over a rolling 30-day window.

For 1,000,000 eligible requests, a 99.9% success objective permits at most 1,000 unsuccessful requests under that definition. The latency threshold and success classification must be explicitly defined.

Do not treat every HTTP 200 as business success. A payment API may return `202 Accepted` while processing continues. Define separate SLIs for:
- API acceptance availability and latency.
- Payment processing completion within a business deadline.
- Ledger posting success.
- External settlement completion, where the platform owns or measures that stage.

### Error-budget policy

Agree in advance what happens when the budget is consumed: prioritize reliability work, restrict risky releases, reduce change scope, or invoke a defined review. An error budget is a decision mechanism, not merely a dashboard number.

---

## 7. Alerting and dashboards

### Alert design

An alert should identify user impact or a condition requiring action. Prefer symptom-based alerts (availability, latency, failed business outcomes) and use resource alerts to diagnose or prevent impact.

Good alerts include:
- Clear title and affected service/business journey.
- Severity and customer impact.
- SLI/SLO context and evaluation window.
- Dashboard and runbook links.
- Owner and escalation route.
- A condition that is actionable by the receiving team.

Avoid alerting on every transient CPU spike or every individual exception. Use sustained conditions, aggregation, deduplication, and maintenance windows where appropriate.

### Useful dashboard views

1. **Business journey:** payment acceptance, processing, ledger posting, settlement, reconciliation, notification.
2. **Service overview:** RED metrics, saturation, dependency health, SLO burn.
3. **Runtime:** JVM, thread pools, connection pools, GC, pod health.
4. **Messaging:** Kafka throughput, lag, retries, dead-letter queue depth.
5. **Data stores:** query latency, locks, pool wait, replication/failover health.
6. **Platform:** node/pod capacity, HPA behavior, restarts, CPU throttling.
7. **Release health:** version, deployment time, error/latency change, rollback status.

Dashboards should answer a question and support a decision. Avoid charts with no owner or operational use.

---

## 8. Incident management

A practical incident lifecycle:

1. **Detect:** alert, customer report, business reconciliation, or operational observation.
2. **Triage:** confirm impact, scope, start time, affected journeys, and severity.
3. **Assign roles:** incident commander, technical lead, communications lead, and relevant service owners.
4. **Mitigate:** restore safe service first; examples include traffic shifting, disabling a noncritical feature, scaling a bottleneck, pausing a consumer, or rolling back a release.
5. **Communicate:** provide timely, factual updates to stakeholders and customer-facing teams.
6. **Recover:** verify service health and business correctness, not just HTTP availability.
7. **Review:** produce a blameless post-incident review and track corrective actions.

### Severity model (illustrative)

| Severity | Example | Response approach |
|---|---|---|
| SEV-1 | Widespread payment processing outage, data integrity risk | Immediate incident command and executive/customer communications |
| SEV-2 | Major service degradation or significant regional impact | Urgent coordinated response |
| SEV-3 | Limited impact with workaround | Team-led response and tracked remediation |
| SEV-4 | Minor issue or low-risk defect | Normal prioritization |

Use the organization's formal severity definitions and escalation policy.

### Runbook contents

- Purpose, owner, and last-reviewed date.
- Symptoms and customer impact.
- Dashboards, alerts, and relevant logs/traces.
- Safe diagnostic commands and queries.
- Mitigation steps with preconditions and rollback instructions.
- Escalation contacts and decision points.
- Recovery verification and business reconciliation steps.

---

## 9. Root-cause analysis and postmortems

A good postmortem explains how the system behaved and why safeguards did not prevent or limit the impact. It does not assign blame.

Include:
- Concise impact statement and duration.
- Detection method and detection delay.
- Timeline with evidence.
- Technical and organizational contributing factors.
- What worked and what did not.
- Why existing alerts, tests, controls, or runbooks were insufficient.
- Corrective actions with owners, due dates, and measurable completion criteria.

Separate immediate fixes from systemic improvements. Examples: add a missing timeout, cap retries, introduce idempotency, improve capacity headroom, add a business-level SLI, or make a deployment safer.

---

## 10. Production readiness for Spring Boot on OpenShift

### Application readiness

- Liveness probe detects a process that cannot make progress; it should not restart a service merely because a downstream dependency is temporarily unavailable.
- Readiness probe controls whether a pod should receive traffic. Include startup and dependency considerations without creating cascading unavailability.
- Expose health details securely; do not leak secrets or internal topology publicly.
- Configure graceful shutdown and connection draining.
- Set resource requests/limits based on measured load and JVM/container behavior.
- Verify HPA signals, min/max replicas, scale-up/down behavior, and downstream capacity.
- Ensure application timeouts, connection-pool limits, retry policies, and concurrency limits are consistent.
- Ensure telemetry exporters fail safely and do not exhaust memory or threads.

### Operational readiness

- Dashboards and actionable alerts exist.
- Runbooks and ownership are documented.
- On-call and escalation paths are tested.
- SLOs and error-budget policy are agreed.
- Backup, restore, failover, and disaster-recovery procedures are exercised.
- Deployment, rollback, and feature-flag procedures are verified.
- Security logging, data masking, retention, and access controls are approved.
- Reconciliation and replay procedures exist for asynchronous financial workflows.

---

## 11. Banking example: trace a payment end to end

```text
Mobile/Web Client
   |
API Gateway  [trace: T]
   |
Payment Service
   |-- validate request
   |-- authorize / risk check ----> Risk Service
   |-- persist payment intent
   |
Kafka: payment-accepted
   |
Ledger Consumer
   |-- idempotency check
   |-- debit/credit posting
   |
External Payment Rail
   |
Settlement / Reconciliation
   |
Notification Service
```

Operational questions to answer:
- Was the request accepted, rejected, or left in an unknown outcome?
- Was the payment intent persisted?
- Was the Kafka event published and consumed?
- Is consumer lag increasing?
- Was the ledger posting committed exactly once at the business level through idempotency and transaction design?
- Did the external rail accept the instruction, and has settlement actually occurred?
- Is the notification delayed while the payment itself is complete?

A timeout after sending a request does not prove the operation failed. The caller may not know whether the downstream system committed the operation. Use idempotency keys, status lookup, durable workflow state, and reconciliation. Do not blindly retry a non-idempotent financial operation.

Kafka delivery guarantees do not automatically make an external database or HTTP side effect exactly-once. Design consumer idempotency and transactional boundaries explicitly.

### Example incident

**Symptom:** payment API latency is normal, but payments are not reaching the settled state within the target window.

**Investigation:**
1. Business dashboard shows acceptance is healthy but settlement completion is falling.
2. Trace samples show payment events are produced successfully.
3. Kafka dashboard shows consumer lag rising for the ledger consumer group.
4. Consumer logs show repeated database lock timeouts.
5. Database metrics show lock contention on a hot account/ledger partition.

**Mitigation and prevention:**
- Follow the approved process to reduce contention or pause unsafe processing.
- Protect ordering and account-level correctness.
- Recover consumers gradually and monitor lag.
- Reconcile affected payment IDs against ledger and external-rail records.
- Improve partitioning/contention strategy, query/index design, consumer concurrency, and alerts for settlement-age and lag.

This is an illustrative scenario; the correct mitigation depends on the ledger's consistency and recovery design.

---

## 12. Architect-level interview questions

1. How would you design observability standards for 50 Spring Boot microservices?
2. Explain the difference between logs, metrics, and distributed traces. When would you use each?
3. How do you propagate trace context through Kafka?
4. How do you prevent telemetry from affecting application availability?
5. Define an SLI and SLO for a payment API that returns `202 Accepted`.
6. Why can average latency look healthy while customers experience slowness?
7. How would you alert on Kafka lag without creating noisy alerts?
8. What is the difference between liveness and readiness probes?
9. How do you design a blameless postmortem?
10. A downstream timeout occurs after a payment request. How do you determine whether retry is safe?
11. What dashboards would you require before production go-live?
12. How would you use error budgets to influence release decisions?

### Strong answer structure

For architecture and incident questions, answer in this order:

1. Business impact and assumptions.
2. Signals and measurable SLIs.
3. Architecture/instrumentation approach.
4. Alerting and operational ownership.
5. Failure handling and recovery.
6. Security, privacy, and compliance.
7. Trade-offs and validation in production-like tests.

---

## 13. Hands-on exercises

1. Define RED metrics for a Spring Boot payment API.
2. Propose an SLI/SLO for API acceptance and a separate SLI for payment completion.
3. Design trace propagation from REST to Kafka consumer.
4. Create a dashboard specification for Kafka lag, consumer errors, and settlement age.
5. Write a runbook for elevated database connection-pool wait time.
6. Draft a blameless postmortem for a payment processing delay.
7. Review a production-readiness checklist for a new microservice.

## 14. Key architect takeaways

- Instrument business outcomes, not only infrastructure.
- Use logs, metrics, and traces as complementary evidence.
- Propagate trace context across asynchronous boundaries.
- Define SLOs around customer and business journeys.
- Alert on actionable symptoms and meaningful burn rates.
- Protect sensitive data in telemetry.
- Treat incident response, reconciliation, and recovery as part of architecture.
- A system is not production-ready until teams can detect, diagnose, mitigate, and safely recover from failures.
