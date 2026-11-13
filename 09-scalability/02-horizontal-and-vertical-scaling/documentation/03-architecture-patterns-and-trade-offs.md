# Architecture Patterns and Trade-offs — Horizontal and Vertical Scaling

## Topic-specific considerations
1. Vertical scaling increases resources per instance but has hardware and cost ceilings.
2. Horizontal scaling adds instances and requires statelessness or explicit state coordination.
3. Account for startup time, load distribution, session state, connection pools, and shared dependencies.
4. Use load shedding and rate limits when demand exceeds safe capacity.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
