# Architecture and Optimization Options

## Topic-specific design considerations
1. Read execution plans and distinguish index access, full scans, joins, sorts, and cardinality-estimation errors.
2. Use selective, workload-aligned indexes; account for write amplification and storage cost.
3. Avoid N+1 ORM queries, over-fetching, unbounded result sets, and inefficient pagination.
4. Measure lock waits, transaction duration, connection pool wait, IOPS, cache hit ratio, and replication lag.
5. Validate query changes with representative data volume and bind-variable distributions.

## Optimization sequence
1. Remove unnecessary work and network hops.
2. Fix inefficient queries and data access.
3. Bound concurrency and queueing.
4. Apply caching only where freshness and correctness permit.
5. Tune JVM/runtime and infrastructure from profiling evidence.
6. Scale horizontally only after checking dependency capacity.

Record expected benefit, correctness risk, complexity, cost, rollback plan, and measured result.
