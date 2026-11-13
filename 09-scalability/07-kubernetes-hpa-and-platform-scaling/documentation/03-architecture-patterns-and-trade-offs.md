# Architecture Patterns and Trade-offs — Kubernetes HPA and Platform Scaling

## Topic-specific considerations
1. Select metrics that represent workload pressure; CPU alone may not reflect queueing or I/O saturation.
2. Set min/max replicas, scale-up/down policies, stabilization, and resource requests accurately.
3. Understand pod scheduling, node capacity, cluster autoscaling, startup latency, and disruption budgets.
4. Test scaling behavior and dependency protection under bursts and partial outages.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
