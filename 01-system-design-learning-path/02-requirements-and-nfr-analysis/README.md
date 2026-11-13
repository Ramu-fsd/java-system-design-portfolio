# 02 — Requirements and NFR Analysis

A system architecture is only as good as the requirements and workload assumptions behind it. This module provides a practical method for discovering, quantifying, prioritizing, and validating requirements for enterprise banking systems.

## Learning objectives

- Separate business outcomes, functional requirements, constraints, and quality attributes.
- Convert vague NFR statements into measurable acceptance criteria.
- Model normal, peak, burst, and exceptional workloads.
- Define availability, latency, throughput, durability, consistency, RTO, and RPO.
- Use SLI, SLO, and SLA correctly.
- Prioritize requirements and make trade-offs explicit.
- Build an NFR baseline that engineering and operations can test.

## 1. Requirement categories

| Category | Meaning | Banking example |
|---|---|---|
| Business objective | Outcome the organization wants | Reduce payment completion time |
| Functional requirement | Capability the system must provide | Submit a payment and retrieve its status |
| Quality attribute / NFR | How well the system must operate | 99.95% monthly availability |
| Constraint | Mandatory boundary | Deploy on approved OpenShift platform |
| Assumption | Unverified input used for design | Peak traffic is five times average |
| Acceptance criterion | Observable condition for sign-off | p95 latency remains below target at agreed load |

Avoid writing an NFR as “the application should be fast” or “highly available.” Define the measurement, threshold, scope, time window, and test method.

## 2. Requirements discovery questions

### Business and scope
- Which customer or operational problem are we solving?
- Which journeys are critical: login, balance inquiry, payment initiation, settlement, reporting?
- What is explicitly out of scope?
- Which systems are authoritative for customer, account, balance, and payment data?
- What is the business impact of delay, duplicate processing, or unavailability?

### Workload
- How many registered, monthly active, and daily active users?
- What are average and peak requests per second?
- What is the read/write ratio?
- Are there predictable peaks such as salary days, market opening, month-end, or batch windows?
- What are the request and response payload sizes?
- How much data is created daily, and how long must it be retained?
- Are there bulk jobs, scheduled jobs, or downstream consumers?

### Reliability and recovery
- What availability is required for each journey?
- Which failures must be tolerated without customer-visible interruption?
- What are the approved RTO and RPO?
- Is regional failover required, and which region owns writes?
- How will backup restoration and failover be tested?

### Security and compliance
- What authentication strength is required?
- Which roles and service identities may perform each operation?
- What data is sensitive, regulated, or subject to residency constraints?
- What audit evidence and retention are required?
- Which encryption, key-management, and secrets-management standards apply?

## 3. Convert vague NFRs into measurable requirements

Example: “Payment API must be fast.”

A measurable version could be:

> Under the agreed peak workload of 1,000 accepted requests per second, 95% of successful payment-initiation API responses shall complete within 700 ms, measured at the API edge over a 15-minute steady-state test. The measurement excludes asynchronous settlement completion.

This statement defines:
- Workload
- Success condition
- Percentile
- Threshold
- Measurement boundary
- Test duration
- Important exclusion

Example: “The system must be highly available.”

> The payment-initiation capability shall achieve 99.95% monthly availability, excluding only formally approved maintenance windows defined by the service agreement. Availability is measured using successful eligible requests at the service edge.

Define what counts as an eligible request and how errors are classified. Do not hide dependency failures by excluding them without agreement.

## 4. Banking NFR baseline — illustrative example

The following values are sample targets for design exercises, not universal banking standards. Confirm actual targets with business owners, risk, security, compliance, and operations.

| Attribute | Illustrative target | Measurement / design notes |
|---|---:|---|
| Payment API availability | 99.95% monthly | Measure successful eligible requests |
| Balance API availability | 99.9% monthly | Separate read journey from payment write path |
| Balance read latency | p95 ≤ 300 ms | Include edge-to-service response time |
| Payment acceptance latency | p95 ≤ 700 ms | Acceptance response, not end-to-end settlement |
| Peak payment throughput | 1,000 TPS | Confirm sustained and burst duration |
| Error rate | < 0.1% for eligible requests | Separate business rejections from technical failures |
| Recovery time objective | 30 minutes | Maximum agreed time to restore service |
| Recovery point objective | 5 minutes | Maximum tolerable data-loss window |
| Audit retention | Per approved policy | Define immutable evidence and retrieval requirements |
| Data encryption | In transit and at rest | Include key ownership and rotation |
| Capacity headroom | 30% above forecast peak | Validate through load and stress testing |

A target without a measurement method is not an actionable NFR.

## 5. Availability, SLI, SLO, and SLA

- **SLI (Service Level Indicator):** the measured signal, such as the proportion of eligible requests that succeed.
- **SLO (Service Level Objective):** the internal reliability objective, such as 99.95% successful requests per month.
- **SLA (Service Level Agreement):** the formal commitment to customers or consumers, including remedies or consequences when applicable.

Example:

- SLI: successful eligible payment API requests / total eligible payment API requests.
- SLO: 99.95% over a calendar month.
- SLA: contractually agreed commitment; it may use different exclusions and consequences.

Do not assume an SLO and SLA are identical.

### Error-budget illustration

For a 30-day month:
- Total minutes = 30 × 24 × 60 = 43,200.
- At 99.95% availability, allowed unavailability = 0.05% × 43,200 = 21.6 minutes.

This is a simplified time-based illustration. Request-based SLI calculations can produce a different result.

## 6. RTO and RPO

- **RTO:** maximum acceptable elapsed time to restore a service after a disruption.
- **RPO:** maximum acceptable data-loss window measured in time.

Example:
- RTO = 30 minutes.
- RPO = 5 minutes.

Architecture implications may include:
- Multi-AZ deployment for availability-zone failures.
- Database backups and point-in-time recovery.
- Cross-region replication where the RPO requires it.
- Documented traffic failover and dependency recovery.
- Tested reconciliation for in-flight payment operations.

A replication technology does not automatically prove that the target RPO is met. Measure lag, failover duration, data consistency, and recovery behavior in exercises.

## 7. Workload modelling and capacity estimation

Use a transparent model:

1. Active users per day.
2. Average actions per active user.
3. Requests per day.
4. Average requests per second.
5. Peak multiplier.
6. Read/write ratio.
7. Payload size and data growth.
8. Concurrency and long-running requests.

Illustrative example:
- 2 million daily active users.
- 10 API actions per user per day.
- 20 million requests/day.
- Average rate = 20,000,000 / 86,400 ≈ 231 requests/sec.
- Peak multiplier = 5.
- Estimated peak = 231 × 5 ≈ 1,155 requests/sec.

Do not size infrastructure solely from average TPS. Include burst duration, CPU per request, database connection limits, downstream quotas, queue lag, and recovery traffic after an outage.

### Important workload dimensions

| Dimension | Why it matters |
|---|---|
| Average TPS | Baseline resource consumption |
| Peak TPS | Capacity requirement |
| Burst duration | Determines whether queues or autoscaling can absorb spikes |
| Concurrency | Drives threads, connections, memory, and downstream pressure |
| Read/write ratio | Influences database and cache design |
| Payload size | Affects network, memory, and serialization |
| Data growth | Affects storage, indexes, backup, and retention |
| Fan-out | One request may generate multiple downstream calls |
| Retry amplification | Failures can multiply load during incidents |

## 8. Performance test strategy

- **Baseline test:** establish normal performance.
- **Load test:** validate expected workload.
- **Stress test:** identify the breaking point and failure behavior.
- **Spike test:** validate sudden traffic increases.
- **Soak test:** detect leaks, resource drift, and long-duration instability.
- **Failover test:** measure performance and correctness during dependency or zone failure.

Capture p50, p95, and p99 latency; throughput; error rate; CPU; memory; garbage collection; thread pools; connection pools; database waits; queue lag; and downstream latency.

Averages alone hide tail-latency problems.

## 9. Prioritize requirements

Use a simple classification:
- **Must:** legal, security, financial correctness, or launch-critical.
- **Should:** materially improves customer experience or operational quality.
- **Could:** useful but deferrable.
- **Won't now:** explicitly excluded from the current release.

For every Must requirement, identify:
- Owner
- Metric and threshold
- Validation method
- Dependency
- Consequence of failure

Security, financial correctness, auditability, and regulatory constraints should not be treated as optional polish.

## 10. NFR traceability template

| ID | Requirement | Metric / target | Scope | Validation | Owner |
|---|---|---|---|---|---|
| NFR-AV-01 | Payment API availability | 99.95% monthly | Payment initiation | SLI dashboard and monthly report | Service owner |
| NFR-PERF-01 | Payment acceptance latency | p95 ≤ 700 ms at agreed peak | API edge to response | Load test | Performance lead |
| NFR-DR-01 | Recovery time | ≤ 30 minutes | Critical payment capability | DR exercise | SRE / operations |
| NFR-DR-02 | Recovery point | ≤ 5 minutes | Payment records | Restore and replication test | Data owner |
| NFR-SEC-01 | Data protected in transit | Approved TLS baseline | All network hops | Security test / configuration audit | Security |

Adapt the table to the system. Avoid copying targets without validating their business meaning.

## 11. Common architect-level interview questions

1. How do you gather NFRs when the business gives only functional requirements?
2. How do you convert “high performance” into measurable acceptance criteria?
3. Explain the difference between p95 and average latency.
4. How would you estimate peak TPS for a payment platform?
5. What is the difference between RTO and RPO?
6. How do you calculate an error budget for 99.9% and 99.99% availability?
7. How do you prioritize conflicting NFRs such as latency, consistency, and cost?
8. How do you prove that a system meets its availability target?
9. What tests are needed before approving a production release?
10. How do you account for downstream dependency limits and retry amplification?

## Suggested hands-on deliverables

- `requirements-discovery.md`
- `banking-nfr-catalog.md`
- `workload-and-capacity-model.md`
- `slo-sli-error-budget.md`
- `rto-rpo-and-dr-strategy.md`
- `nfr-traceability-matrix.md`

## Next module

`03-capacity-estimation-and-performance` — deeper TPS, concurrency, CPU, memory, database, Kafka, Redis, network, and Kubernetes/OpenShift capacity calculations.
