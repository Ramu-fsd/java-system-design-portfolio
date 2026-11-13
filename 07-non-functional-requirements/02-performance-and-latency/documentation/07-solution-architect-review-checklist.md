# Solution Architect Review Checklist — Performance and Latency

- [ ] Business journey and criticality documented.
- [ ] NFR statements measurable and testable.
- [ ] Workload, data volume, peak, burst, and growth assumptions recorded.
- [ ] Measurement boundary and dependency map clear.
- [ ] Failure modes and degraded behavior documented.
- [ ] Security, privacy, audit, and data correctness reviewed.
- [ ] Recovery paths and operational ownership defined.
- [ ] Test evidence demonstrates agreed targets.
- [ ] Residual risks and exceptions have named approvers.

## Topic prompts
- Specify latency percentiles (p50, p95, p99) for named operations; averages hide tail latency.
- Measure end-to-end latency and component latency separately, including queue wait, database time, and downstream calls.
- Define workload shape: steady-state, peak, burst, ramp-up, payload size, read/write mix, and concurrency.
- Use load, stress, spike, soak, and capacity tests; test realistic data volumes and cache hit ratios.
- Set timeouts from an end-to-end deadline and propagate remaining time across service calls.
