# Architecture Patterns and Trade-offs — Stateless Services and Elasticity

## Topic-specific considerations
1. Keep durable business state in authoritative data stores rather than local process memory.
2. Externalize sessions and shared state where required; define consistency and failure behavior.
3. Use readiness, graceful shutdown, connection draining, and safe rolling deployments.
4. Set autoscaling thresholds, minimum/maximum replicas, cooldowns, and stabilization windows.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
