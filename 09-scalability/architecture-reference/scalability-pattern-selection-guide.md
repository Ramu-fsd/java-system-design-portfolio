# Scalability Pattern Selection Guide

| Observed bottleneck | First investigations | Potential options |
|---|---|---|
| CPU-bound service | Profiling, allocation, serialization | Optimize work, vertical scale, horizontal scale |
| DB read pressure | Query plans, indexes, read/write mix | Query optimization, read replicas, cache |
| DB write pressure | Locks, indexes, transaction scope | Optimize writes, partitioning, workload separation |
| Hot Kafka partition | Key distribution, per-key ordering | Revisit key, partition strategy, isolate workload |
| Slow downstream | Latency, quota, concurrency | Bulkhead, rate limit, queue, contract change |
| Static asset origin load | Cache headers, cache hit ratio | CDN and immutable asset versioning |

Choose patterns only after validating data semantics, dependency capacity, operational complexity, and cost.
