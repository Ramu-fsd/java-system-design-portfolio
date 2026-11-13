# Concurrency and consistency — Hospital bed and ICU management

## Current implementation
`ConcurrentHashMap.compute` provides atomic updates for a single key within one JVM. This is useful for demonstrating a guarded state transition but is not a distributed lock.

## Production concerns
- Two clients may attempt the same business action concurrently.
- A retry may repeat a command after a timeout even though the first attempt succeeded.
- Multiple application replicas do not share in-memory state.
- Database, cache and event broker updates can fail independently.

## Recommended controls
1. Enforce invariants at the database boundary.
2. Use optimistic locking for contested records, with bounded retry policy.
3. Use idempotency keys for externally retried commands.
4. Use unique constraints to prevent duplicate business records.
5. Use outbox/CDC for reliable event publication.
6. Define consistency expectations for read models and caches.

## Domain-specific examples
For seat, room, bed or parking allocation, reserve a resource atomically and expire abandoned holds. For finance, use ledger entries and balanced postings rather than treating a mutable balance as the only source of truth. For queues, define ordering, fairness, visibility timeout and dead-letter behavior.
