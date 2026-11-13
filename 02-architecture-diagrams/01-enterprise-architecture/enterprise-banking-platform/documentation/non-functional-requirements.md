# Non-Functional Requirements

These are **initial design targets for discussion**, not measured guarantees. Validate them through workload modeling, load tests, resilience tests and business sign-off.

| Area | Illustrative target / requirement | Design response |
|---|---|---|
| Availability | 99.95% monthly for customer-facing transfer APIs (proposed) | Multi-AZ deployment, health checks, rolling releases, dependency isolation |
| API latency | p95 under 300 ms for account summary; transfer initiation target agreed separately | Cache suitable reads; avoid synchronous fan-out; profile end-to-end |
| Throughput | Establish peak TPS from business forecast; test at 2x forecast peak | Horizontal scaling, Kafka partition planning, DB capacity testing |
| Durability | No acknowledged ledger posting may be lost | ACID commit, durable storage, backup and recovery validation |
| Consistency | Strong consistency for ledger posting; eventual consistency for notifications/read projections | Separate command and read semantics; expose processing status |
| Security | Encryption in transit and at rest; least privilege; strong customer and service identity | TLS, mTLS internally, KMS, Vault, RBAC, secrets rotation |
| Recovery | Define business-approved RTO/RPO per capability | Multi-AZ, backups, cross-region strategy where required, regular DR exercises |
| Observability | Trace every transfer across services using a correlation/trace ID | OpenTelemetry traces, RED metrics, structured logs, business metrics |
| Scalability | Scale stateless services independently | HPA based on CPU, memory and workload metrics; Kafka lag-aware scaling |
| Maintainability | Independently deployable services with contract compatibility | CI/CD, automated tests, API/event schema governance |
| Compliance | Retention, privacy, audit and residency aligned to jurisdiction | Data classification, access reviews, immutable audit controls |

## Capacity planning inputs

Collect average and peak TPS, burst duration, read/write ratio, payload size, concurrency, daily transaction volume, retention, consumer lag tolerance, database connection budget and growth forecast.

## Reliability guardrails

- Set explicit connect, read and overall request deadlines.
- Retry only transient failures and only when the operation is idempotent.
- Use exponential backoff with jitter and bounded attempts.
- Apply circuit breakers and bulkheads to unstable dependencies.
- Define Kafka retention, replication factor, min in-sync replicas and producer durability settings based on the failure model.
- Alert on SLO burn rate, payment failure rate, ledger posting latency, reconciliation breaks and consumer lag.
