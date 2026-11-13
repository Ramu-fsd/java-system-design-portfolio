# Scalability Architecture Review Checklist

- [ ] Growth drivers, workload mix, peak, burst, and data volume are documented.
- [ ] Bottleneck evidence exists before selecting a scaling pattern.
- [ ] Application and dependency capacity are modeled together.
- [ ] Stateful behavior, partition keys, and consistency are explicit.
- [ ] Autoscaling has safe bounds, stabilization, and dependency guardrails.
- [ ] Backpressure, admission control, and overload behavior are defined.
- [ ] Load, stress, spike, soak, and failure tests validate the design.
- [ ] Cost, headroom, operations, and recovery are considered.
