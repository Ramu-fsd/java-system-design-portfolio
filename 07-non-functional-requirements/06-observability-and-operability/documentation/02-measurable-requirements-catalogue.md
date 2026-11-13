# Measurable Requirements Catalogue — Observability and Operability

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
- Define SLIs and SLOs for critical journeys and publish service dashboards.
- Use structured logs with correlation/trace IDs; exclude secrets, credentials, and unnecessary personal data.
- Instrument distributed traces across synchronous calls and asynchronous message processing.
- Create actionable alerts based on user impact, SLO burn rate, and actionable symptoms.
- Document runbooks, ownership, escalation, deployment rollback, and incident communication.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
