# Architecture and Design Considerations — Performance and Latency

## Design considerations
1. Specify latency percentiles (p50, p95, p99) for named operations; averages hide tail latency.
2. Measure end-to-end latency and component latency separately, including queue wait, database time, and downstream calls.
3. Define workload shape: steady-state, peak, burst, ramp-up, payload size, read/write mix, and concurrency.
4. Use load, stress, spike, soak, and capacity tests; test realistic data volumes and cache hit ratios.
5. Set timeouts from an end-to-end deadline and propagate remaining time across service calls.

## Dependency analysis
For each dependency document criticality, timeout/deadline, failure modes, isolation mechanism, and recovery approach.

## Architecture decision prompts
- Which quality attribute is optimized?
- Which alternatives were considered?
- What are the cost, complexity, security, and operational trade-offs?
- What assumptions and capacity limits apply?
- What evidence would cause the decision to be revisited?

For OpenShift/ROSA on AWS, align pod replicas, requests/limits, probes, autoscaling, disruption budgets, topology spread, ingress, secrets, and telemetry. Validate downstream capacity before scaling pods.
