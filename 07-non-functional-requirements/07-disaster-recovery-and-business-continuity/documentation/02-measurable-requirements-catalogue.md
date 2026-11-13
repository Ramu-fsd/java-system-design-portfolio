# Measurable Requirements Catalogue — Disaster Recovery and Business Continuity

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
- Define RTO and RPO per business capability and data set, approved by business and risk owners.
- Distinguish backup restore, pilot light, warm standby, and active-active strategies.
- Document regional dependencies, replication mode, DNS/network failover, secrets, identity, and external connectivity.
- Test restore and regional recovery end to end; record achieved RTO/RPO and data-loss behavior.
- Define failback, reconciliation, customer communication, and decision authority.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
