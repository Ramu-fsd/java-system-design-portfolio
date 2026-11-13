# Performance and Resilience Test Strategy

Test baseline, load, stress, spike, soak, capacity, failover, dependency latency, and recovery. Include realistic data volume, payload, read/write mix, authentication, TLS, and downstream behavior.

Observe p95/p99, errors, throughput, saturation, queue lag, DB pool wait, cache hit ratio, and GC. Test retry storms, connection exhaustion, Kafka rebalance, slow DB, unavailable identity, and partial network failures.

A passing test requires correctness as well as performance: no duplicate financial effects, lost accepted work, or unexplained state divergence.
