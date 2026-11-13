# Observability Architecture

## 1. Purpose

This reference design explains how to observe a Java 21 / Spring Boot banking platform running on OpenShift on AWS (ROSA), with Kafka/Confluent, Redis, PostgreSQL/Oracle and Splunk.

Observability should answer three questions:
1. Is the customer journey healthy?
2. If not, where is the failure or latency introduced?
3. What changed, who is affected, and what action restores service safely?

## 2. Three pillars plus business signals

### Logs
Use structured JSON logs with consistent fields:
- timestamp, severity, service, version, environment, region and pod.
- trace_id, span_id, request_id and correlation_id where available.
- event name, outcome, duration and dependency name.
- sanitized business reference such as transfer ID only where policy permits.

Do not log access tokens, passwords, CVV, full account numbers, secrets, private keys or unnecessary personal data. Mask or tokenize sensitive identifiers. Keep security/audit records subject to separate access, retention and tamper-resistance controls.

### Metrics
Use Micrometer instrumentation in Spring Boot and platform metrics for:
- request rate, error rate and duration (RED).
- CPU, memory, restarts, throttling and saturation (USE).
- JVM heap, allocation, GC pauses, thread counts and virtual-thread behavior.
- HTTP client pool usage, DB pool active/idle/pending and acquisition wait.
- Kafka consumer lag, event age, processing duration, retry and DLQ counts.
- Redis latency, hit ratio, memory and evictions.

Prefer bounded metric labels. Never use transfer IDs, customer IDs, account numbers, raw URLs or exception messages as metric labels; high-cardinality labels can overload the metrics backend.

### Distributed traces
Instrument inbound and outbound calls with OpenTelemetry-compatible propagation. Preserve W3C trace context across HTTP and supported messaging boundaries. Trace the customer journey through gateway, services, database calls and Kafka processing where instrumentation supports it.

For asynchronous messaging, propagate trace context in message headers. A consumer span should link to the producer context; long-running asynchronous workflows may be better represented with span links rather than one extremely long parent-child trace.

### Business signals
Technical success does not always mean business success. Track safe aggregate indicators such as:
- transfer accepted, posted, rejected and pending counts.
- reconciliation breaks and duplicate/idempotency conflict counts.
- payment processing age and stuck workflow counts.
- notification delivery delay.

Never expose sensitive transaction details in broad operational dashboards.

## 3. Correlation strategy

- Generate or validate a request ID at the edge.
- Use W3C `traceparent` propagation for distributed tracing.
- Carry a stable business workflow reference (for example, transfer reference) only where authorized and sanitized.
- Include identifiers in logs and trace attributes under the data-classification policy.
- Do not trust arbitrary client-supplied IDs as authorization evidence.
- Ensure asynchronous Kafka producers and consumers preserve trace context.

## 4. Splunk integration

A typical flow:
1. Applications emit structured logs to stdout/stderr.
2. The cluster logging agent or approved collector forwards logs.
3. Splunk indexes approved fields and supports search, dashboards and alerting.
4. Access is role-based; sensitive indexes and audit data have restricted access.
5. Retention and deletion follow the organization's records, privacy and regulatory policies.

Avoid duplicate ingestion from multiple agents. Define source types, field extraction, timestamp parsing, masking and index routing consistently.

## 5. Dashboards

### Executive / service health
- Successful customer journeys.
- Availability and SLO attainment.
- p50/p95/p99 latency.
- Traffic, error rate and active incidents.
- Error-budget consumption.

### Java / Spring Boot
- Heap used and committed, GC pause and frequency.
- CPU and container throttling.
- Thread and virtual-thread counts.
- HTTP server concurrency and request queueing.
- Connection-pool active, idle, pending and wait time.
- Pod restarts, readiness and deployment version.

### Kafka
- Consumer lag and oldest event age.
- Records in/out, processing latency and error rate.
- Rebalances, failed fetches, under-replicated partitions.
- Retry and DLQ rates.

### Database and cache
- DB connections, pool wait, slow queries, locks, deadlocks and replication lag.
- Redis latency, hit/miss ratio, evictions, memory and connection saturation.

## 6. Alert design

Alerts should be actionable and tied to customer impact or imminent risk:
- SLO burn-rate alerts for fast and slow budget consumption.
- Sustained error-rate or latency degradation.
- Critical journey synthetic check failure.
- Kafka event age/lag beyond business tolerance.
- DB pool saturation, lock contention or replication lag.
- Pod crash loops, unavailable replicas or pending pods.
- Reconciliation mismatch or ledger invariant violation.

Avoid paging on every CPU spike or isolated transient exception. Use warning alerts for early investigation and paging alerts for urgent customer impact or risk. Include a runbook link, owner, severity and diagnostic context.

## 7. Security and privacy

- Enforce least-privilege access to logs, traces and dashboards.
- Mask sensitive fields before export where possible.
- Encrypt telemetry in transit and at rest.
- Restrict production data access and audit searches.
- Define retention and data residency requirements.
- Ensure debug logging cannot accidentally expose credentials or financial data.

## 8. Implementation sequence

1. Agree log schema and sensitive-data policy.
2. Standardize request IDs and trace propagation.
3. Add Micrometer metrics and OpenTelemetry instrumentation.
4. Configure cluster collection and Splunk ingestion.
5. Build service and business-journey dashboards.
6. Define SLI/SLO calculations and alert thresholds.
7. Attach runbooks and on-call ownership.
8. Validate with synthetic journeys and controlled failure tests.
