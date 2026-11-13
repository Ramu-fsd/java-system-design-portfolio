# Architecture Patterns and Trade-offs — Enterprise and Fintech Scalability Case Studies

## Topic-specific considerations
1. Scale read-heavy reference data separately from ledger writes.
2. Preserve idempotency, ordering, auditability, and reconciliation when processing increases.
3. Separate critical transaction paths from notifications, analytics, and enrichment workloads.
4. Define safe degradation, quotas, and operational ownership for each dependency.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
