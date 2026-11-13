# Architecture Patterns and Trade-offs — Kafka and Event-Driven Scaling

## Topic-specific considerations
1. Choose partition keys to balance ordering, locality, and load distribution.
2. Consumer parallelism is constrained by partition count for a consumer group.
3. Monitor lag, oldest-event age, processing duration, rebalances, retries, and DLQ volume.
4. Protect databases and downstream APIs with bounded concurrency and backpressure.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
