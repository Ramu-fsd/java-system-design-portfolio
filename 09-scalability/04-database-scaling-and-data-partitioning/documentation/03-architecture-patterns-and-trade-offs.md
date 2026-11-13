# Architecture Patterns and Trade-offs — Database Scaling and Data Partitioning

## Topic-specific considerations
1. Optimize query plans and indexes before adding database replicas or shards.
2. Use read replicas for eligible read workloads and understand replication lag.
3. Partition or shard only with explicit key design, cross-partition query, transaction, and rebalancing plans.
4. Use connection pooling, workload isolation, archival, and bounded transactions.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
