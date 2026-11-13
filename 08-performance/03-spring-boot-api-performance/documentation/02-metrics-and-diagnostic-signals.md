# Metrics and Diagnostic Signals

| Layer | Signals |
|---|---|
| User/API | p50/p95/p99, throughput, error rate, payload |
| JVM | heap after GC, allocation rate, pauses, threads, CPU, native memory |
| Container | CPU throttling, RSS, OOM kills, restarts, network |
| Database | query plans, slow SQL, locks, pool wait, IOPS, connections |
| Kafka | consumer lag, partition skew, processing time, rebalances |
| Redis | hit ratio, evictions, hot keys, memory, command latency |
| Dependencies | timeout rate, latency, quotas, connection saturation |

Correlate signals by trace ID and time window. A single metric rarely proves root cause.
