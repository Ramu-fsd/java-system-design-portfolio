# Architecture and Optimization Options

## Topic-specific design considerations
1. Define latency and throughput SLIs for critical journeys and instrument distributed traces.
2. Correlate logs, metrics, traces, JVM telemetry, database metrics, and Kafka lag using trace/correlation IDs.
3. Alert on user impact and saturation trends, not noisy single-metric thresholds alone.
4. Track capacity headroom, autoscaling delay, throttling, pod restarts, and dependency quotas.
5. Create runbooks for high latency, rising errors, queue growth, memory pressure, and connection exhaustion.

## Optimization sequence
1. Remove unnecessary work and network hops.
2. Fix inefficient queries and data access.
3. Bound concurrency and queueing.
4. Apply caching only where freshness and correctness permit.
5. Tune JVM/runtime and infrastructure from profiling evidence.
6. Scale horizontally only after checking dependency capacity.

Record expected benefit, correctness risk, complexity, cost, rollback plan, and measured result.
