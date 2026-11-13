# Architecture and Optimization Options

## Topic-specific design considerations
1. Measure producer throughput, broker/network capacity, partition distribution, consumer lag, and processing time.
2. Choose partition keys to balance locality, ordering, and skew; a hot key can bottleneck a partition.
3. Tune batching, compression, fetch sizes, poll settings, and concurrency using measured workload.
4. Scale consumers only within partition count and downstream processing capacity.
5. Use idempotent processing and reliable publication patterns; monitor retries, DLQ, rebalances, and oldest-event age.

## Optimization sequence
1. Remove unnecessary work and network hops.
2. Fix inefficient queries and data access.
3. Bound concurrency and queueing.
4. Apply caching only where freshness and correctness permit.
5. Tune JVM/runtime and infrastructure from profiling evidence.
6. Scale horizontally only after checking dependency capacity.

Record expected benefit, correctness risk, complexity, cost, rollback plan, and measured result.
