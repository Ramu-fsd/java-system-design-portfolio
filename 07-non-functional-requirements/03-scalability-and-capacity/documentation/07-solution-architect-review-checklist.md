# Solution Architect Review Checklist — Scalability and Capacity

- [ ] Business journey and criticality documented.
- [ ] NFR statements measurable and testable.
- [ ] Workload, data volume, peak, burst, and growth assumptions recorded.
- [ ] Measurement boundary and dependency map clear.
- [ ] Failure modes and degraded behavior documented.
- [ ] Security, privacy, audit, and data correctness reviewed.
- [ ] Recovery paths and operational ownership defined.
- [ ] Test evidence demonstrates agreed targets.
- [ ] Residual risks and exceptions have named approvers.

## Topic prompts
- Estimate average and peak TPS, concurrency, payload sizes, data growth, retention, and seasonal peaks.
- Scale stateless application replicas horizontally, but validate database connection limits and downstream quotas.
- For Kafka, size partitions and consumers against throughput, ordering keys, processing time, and rebalancing behavior.
- Use admission control, bounded queues, backpressure, rate limits, and load shedding to protect critical paths.
- Capacity-plan the bottleneck, not just the application pods; include database IOPS, connection pools, cache memory, and network.
