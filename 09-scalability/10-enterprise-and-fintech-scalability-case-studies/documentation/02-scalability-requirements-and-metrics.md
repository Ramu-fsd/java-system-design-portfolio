# Scalability Requirements and Metrics

| Area | Measures |
|---|---|
| Demand | Average/peak TPS, concurrency, burst duration, growth |
| User experience | p50/p95/p99 latency, timeout and error rates |
| Application | CPU, memory, thread/connection pools, replica count |
| Database | Connections, IOPS, query latency, locks, replication lag |
| Messaging | Partition utilization, consumer lag, oldest event age |
| Cache/CDN | Hit ratio, origin load, evictions, cache age |
| Platform | Pod pending time, startup, CPU throttling, node headroom |
| Cost | Cost per request/transaction, idle capacity, storage growth |

Define measurement windows, thresholds, and workload context. Autoscaling metrics should reflect real bottlenecks rather than be selected only because they are easy to collect.
