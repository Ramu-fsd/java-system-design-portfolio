# Architecture Patterns and Trade-offs — Distributed Systems and Backpressure

## Topic-specific considerations
1. Use bounded queues, concurrency limits, admission control, rate limits, and load shedding.
2. Apply timeouts, retries with backoff/jitter, circuit breakers, and bulkheads.
3. Use idempotency and durable messaging to handle retries and duplicate delivery safely.
4. Define overload behavior and priority for critical versus optional operations.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
