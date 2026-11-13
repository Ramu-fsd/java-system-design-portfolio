# Architecture and Optimization Options

## Topic-specific design considerations
1. Model steady-state, peak, burst, ramp-up, read/write mix, payload size, authentication, and data volume.
2. Separate load, stress, spike, soak, capacity, and microbenchmark goals.
3. Use JFR, async-profiler or equivalent, APM traces, thread dumps, and database plans to locate bottlenecks.
4. Avoid coordinated omission, unrealistic warm caches, tiny datasets, and single-run conclusions.
5. Record build, config, environment, data, test duration, percentiles, throughput, and saturation.

## Optimization sequence
1. Remove unnecessary work and network hops.
2. Fix inefficient queries and data access.
3. Bound concurrency and queueing.
4. Apply caching only where freshness and correctness permit.
5. Tune JVM/runtime and infrastructure from profiling evidence.
6. Scale horizontally only after checking dependency capacity.

Record expected benefit, correctness risk, complexity, cost, rollback plan, and measured result.
