# Architecture Patterns and Trade-offs — Caching and Content Distribution

## Topic-specific considerations
1. Define cache-aside or other cache patterns, TTL, invalidation, and stale-read tolerance.
2. Prevent cache stampedes and hot-key overload with coalescing, jitter, and partitioning.
3. Use CDN/edge caching for suitable static assets and public cacheable responses.
4. Keep sensitive or user-specific content private and set cache headers deliberately.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
