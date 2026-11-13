# Measurable Requirements Catalogue — Availability and Reliability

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
- Define an availability SLI from successful eligible requests, excluding documented client errors and planned maintenance only when the SLO policy permits.
- Set service-level objectives (SLOs) and error budgets; do not equate infrastructure uptime with end-to-end user availability.
- Use multi-AZ deployment, health checks, load balancing, graceful degradation, and dependency isolation where justified.
- Model correlated failures: shared database, identity provider, DNS, network, secrets manager, and deployment pipeline.
- Validate failover behavior with controlled game days and measure recovery, not merely instance replacement.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
