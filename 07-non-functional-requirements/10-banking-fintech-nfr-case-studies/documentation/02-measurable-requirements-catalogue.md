# Measurable Requirements Catalogue — Banking and Fintech NFR Case Studies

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
- Separate authorization, acceptance, settlement, posting, and notification states; define the exact success boundary.
- Specify transaction integrity, idempotency, duplicate prevention, auditability, reconciliation, and traceability.
- Define peak and burst traffic for payroll, market open/close, batch windows, and month-end.
- Protect customer and financial data with classification, least privilege, encryption, retention, and controlled access.
- Design operational controls for suspense states, delayed processors, partial outages, and manual repair.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
