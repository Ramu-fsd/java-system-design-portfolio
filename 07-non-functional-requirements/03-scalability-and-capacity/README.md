# Scalability and Capacity

## Purpose
Ensure the system can absorb expected growth and bursts without destabilizing shared dependencies.

## Key architecture considerations
- Estimate average and peak TPS, concurrency, payload sizes, data growth, retention, and seasonal peaks.
- Scale stateless application replicas horizontally, but validate database connection limits and downstream quotas.
- For Kafka, size partitions and consumers against throughput, ordering keys, processing time, and rebalancing behavior.
- Use admission control, bounded queues, backpressure, rate limits, and load shedding to protect critical paths.
- Capacity-plan the bottleneck, not just the application pods; include database IOPS, connection pools, cache memory, and network.

## Real-world example
For a payment platform, estimate peak TPS and transaction mix, then test the full path through API, service, Kafka, database, and external processor. Set safe limits for each dependency.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
