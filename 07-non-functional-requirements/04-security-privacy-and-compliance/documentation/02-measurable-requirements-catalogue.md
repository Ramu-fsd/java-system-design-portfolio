# Measurable Requirements Catalogue — Security, Privacy and Compliance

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
- Define authentication, authorization, service identity, least privilege, and privileged-access controls.
- Classify data and specify encryption in transit and at rest, key ownership, rotation, and secrets handling.
- Define audit-event completeness, tamper resistance, retention, access, and investigation requirements.
- Specify vulnerability remediation SLAs by severity and secure SDLC controls.
- Threat-model trust boundaries, public entry points, service-to-service calls, event streams, and administrative paths.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
