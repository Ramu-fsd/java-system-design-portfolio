# Anti-Patterns and Risk Controls

- Adding replicas without checking database or partner capacity.
- Treating cache as the system of record.
- Increasing Kafka consumers beyond useful partition parallelism.
- Using a hot partition key that serializes a large share of workload.
- Creating unbounded queues or retry storms.
- Sharding before query, index, and data ownership analysis.
- Using CPU-only HPA when the bottleneck is I/O, queue age, or downstream limits.
- Ignoring cost, observability, and recovery complexity.

For every scaling change, define a saturation guardrail, rollback condition, and business-correctness check.
