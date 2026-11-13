# Architecture Patterns and Trade-offs — Capacity Planning and Cost Efficiency

## Topic-specific considerations
1. Estimate average/peak TPS, concurrency, payload size, data growth, retention, and seasonal bursts.
2. Use Little's Law for first-order concurrency estimates and validate with tests.
3. Include CPU, memory, network, storage, IOPS, connections, partitions, quotas, and replication overhead.
4. Balance headroom and resilience against cloud cost; forecast and review actual utilization.

## Pattern selection
- Scale up when a bounded component benefits from more resources and the ceiling is acceptable.
- Scale out when work can be distributed and shared dependencies can sustain added concurrency.
- Partition data/work when a single resource is the limit and partition ownership/query semantics are understood.
- Cache only when freshness and invalidation behavior are acceptable.
- Buffer asynchronous work only when queue age and business deadlines are controlled.

Record cost, consistency, complexity, recovery, and operational trade-offs.
