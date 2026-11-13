# Banking NFR Traceability Matrix — Starter

These rows are illustrative. Replace the targets with approved requirements for the system being designed.

| ID | Requirement | Metric / target | Scope | Validation | Owner |
|---|---|---|---|---|---|
| NFR-AV-01 | Payment initiation availability | 99.95% monthly | Payment API | Request-based SLI | Service owner |
| NFR-AV-02 | Balance inquiry availability | 99.9% monthly | Balance API | Request-based SLI | Account service owner |
| NFR-PERF-01 | Payment acceptance latency | p95 ≤ 700 ms at agreed peak | API edge to acceptance response | Load test | Performance lead |
| NFR-PERF-02 | Balance read latency | p95 ≤ 300 ms | API edge to response | Load test | Performance lead |
| NFR-CAP-01 | Peak request capacity | 1,000 payment TPS (example) | Payment capability | Load and stress test | Platform / service teams |
| NFR-DR-01 | Recovery time | ≤ 30 minutes (example) | Critical payment capability | DR exercise | SRE / operations |
| NFR-DR-02 | Recovery point | ≤ 5 minutes (example) | Payment records | Replication and restore test | Data owner |
| NFR-SEC-01 | Encryption in transit | Approved TLS baseline | All network hops | Security assessment | Security |
| NFR-AUD-01 | Financial state changes auditable | All state transitions attributable | Payment and ledger | Audit evidence review | Product / risk |
| NFR-OBS-01 | Critical journey traceability | Correlation ID across service boundaries | Payment journey | Trace inspection | Service owner |

## Approval fields to add

For each requirement, capture:
- Business owner and technical owner
- Agreed definition and exclusions
- Measurement window and data source
- Test environment and test profile
- Approval date and version
- Known dependencies and risks
