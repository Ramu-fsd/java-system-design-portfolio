# Measurable Requirements Catalogue — Data Integrity and Consistency

Targets are examples for design exercises only; obtain business and risk approval before adopting them.

| ID | Requirement | Example measure | Evidence |
|---|---|---|---|
| NFR-01 | Availability | Eligible successful requests / total eligible requests | SLO dashboard |
| NFR-02 | Performance | p95/p99 for named API under stated load | Load-test report |
| NFR-03 | Capacity | Peak TPS, concurrency, payload and growth | Capacity test |
| NFR-04 | Resilience | Bounded timeout and recovery behavior | Fault-injection test |
| NFR-05 | Security | Approved identity, access, encryption and audit controls | Security assessment |
| NFR-06 | Recovery | Approved RTO/RPO per capability | DR exercise |
| NFR-07 | Operability | Actionable alerts and runbooks | Readiness review |

## Topic-specific requirements
- Identify system of record for each data domain and define ownership boundaries.
- Specify transaction boundaries, isolation needs, uniqueness, referential integrity, and invariants.
- Define consistency expectations for read-after-write, cross-service workflows, caches, and search indexes.
- Use outbox/CDC or equivalent reliable publication patterns for database-to-event consistency.
- Define reconciliation, replay, duplicate handling, retention, archival, and restore validation.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
