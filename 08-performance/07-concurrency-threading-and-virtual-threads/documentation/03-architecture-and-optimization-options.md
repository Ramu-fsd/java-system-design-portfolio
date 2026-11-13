# Architecture and Optimization Options

## Topic-specific design considerations
1. Distinguish CPU-bound and I/O-bound workloads and size execution capacity accordingly.
2. Understand platform threads, virtual threads, synchronization, blocking, pinning considerations, and thread-local usage.
3. Bound concurrent access to databases and external APIs even when virtual threads make request threads cheap.
4. Use backpressure, semaphores, bounded queues, and bulkheads to prevent resource exhaustion.
5. Profile contention, context switching, queue wait, and lock hold time.

## Optimization sequence
1. Remove unnecessary work and network hops.
2. Fix inefficient queries and data access.
3. Bound concurrency and queueing.
4. Apply caching only where freshness and correctness permit.
5. Tune JVM/runtime and infrastructure from profiling evidence.
6. Scale horizontally only after checking dependency capacity.

Record expected benefit, correctness risk, complexity, cost, rollback plan, and measured result.
