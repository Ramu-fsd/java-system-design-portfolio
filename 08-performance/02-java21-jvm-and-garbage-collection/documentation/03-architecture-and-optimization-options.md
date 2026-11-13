# Architecture and Optimization Options

## Topic-specific design considerations
1. Understand heap regions, allocation rate, object lifetime, metaspace, direct buffers, and native memory.
2. Use GC logs, JFR, jcmd, jstat, thread dumps, and heap dumps with a hypothesis.
3. Distinguish allocation pressure, memory leak, retained object graph, CPU saturation, and native-memory growth.
4. Align JVM memory settings with container memory limits and leave headroom for native memory and threads.
5. Benchmark GC changes using representative workloads; do not tune only from a single pause metric.

## Optimization sequence
1. Remove unnecessary work and network hops.
2. Fix inefficient queries and data access.
3. Bound concurrency and queueing.
4. Apply caching only where freshness and correctness permit.
5. Tune JVM/runtime and infrastructure from profiling evidence.
6. Scale horizontally only after checking dependency capacity.

Record expected benefit, correctness risk, complexity, cost, rollback plan, and measured result.
