# Anti-Patterns and Trade-offs

- Increasing replicas before identifying the bottleneck.
- Tuning JVM flags without GC/JFR evidence.
- Using averages instead of tail latency.
- Increasing connection pools without database capacity analysis.
- Adding consumers when partition count or downstream DB is the limit.
- Caching mutable financial state without explicit consistency design.
- Retrying aggressively and creating retry storms.
- Treating a benchmark on toy data as production capacity evidence.

Every optimization trades off cost, complexity, consistency, freshness, and operational risk.
