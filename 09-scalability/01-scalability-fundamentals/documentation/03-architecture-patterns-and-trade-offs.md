# Architecture Patterns and Trade-offs — Scalability Fundamentals

## Topic-specific considerations
1. Distinguish scalability from performance, elasticity, availability, and capacity.
2. Identify the actual bottleneck before choosing a scaling strategy.
3. Model traffic shape, growth, concurrency, data volume, and dependency demand.
4. Use headroom, admission control, and graceful degradation to protect critical journeys.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
