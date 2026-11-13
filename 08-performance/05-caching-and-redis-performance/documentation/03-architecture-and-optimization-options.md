# Architecture and Optimization Options

## Topic-specific design considerations
1. Choose cache-aside, read-through, write-through, or write-behind based on consistency needs.
2. Define TTL, invalidation, stale-read tolerance, key design, value size, and ownership.
3. Prevent cache stampedes with request coalescing, jittered TTLs, and bounded refresh.
4. Monitor hit ratio, evictions, memory fragmentation, hot keys, latency, and connection saturation.
5. Treat Redis as a performance layer, not the source of truth for financial ledger data.

## Optimization sequence
1. Remove unnecessary work and network hops.
2. Fix inefficient queries and data access.
3. Bound concurrency and queueing.
4. Apply caching only where freshness and correctness permit.
5. Tune JVM/runtime and infrastructure from profiling evidence.
6. Scale horizontally only after checking dependency capacity.

Record expected benefit, correctness risk, complexity, cost, rollback plan, and measured result.
