# Measurable Requirements Catalogue — Performance and Latency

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
- Specify latency percentiles (p50, p95, p99) for named operations; averages hide tail latency.
- Measure end-to-end latency and component latency separately, including queue wait, database time, and downstream calls.
- Define workload shape: steady-state, peak, burst, ramp-up, payload size, read/write mix, and concurrency.
- Use load, stress, spike, soak, and capacity tests; test realistic data volumes and cache hit ratios.
- Set timeouts from an end-to-end deadline and propagate remaining time across service calls.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
