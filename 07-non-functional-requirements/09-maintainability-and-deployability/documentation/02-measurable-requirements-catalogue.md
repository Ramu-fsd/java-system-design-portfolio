# Measurable Requirements Catalogue — Maintainability and Deployability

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
- Define modularity, API/event compatibility, coding standards, dependency policy, and ownership.
- Automate build, test, security scanning, artifact promotion, and deployment with traceable approvals.
- Use backward-compatible database and event-schema migrations; support rolling deployment overlap.
- Define rollback or roll-forward strategy, feature flags, canary/blue-green criteria, and verification.
- Track technical debt, operational toil, support documentation, and recovery knowledge.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
