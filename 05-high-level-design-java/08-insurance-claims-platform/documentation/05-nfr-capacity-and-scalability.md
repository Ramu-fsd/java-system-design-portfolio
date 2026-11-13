# NFR, Capacity and Scalability — Insurance Claims Platform

## Illustrative NFR starting point
Illustrative target: claim intake p95 under 1 second; evidence upload uses asynchronous scanning; every decision is attributable and auditable; retention follows jurisdictional policy.

These are discussion starting points, not universal commitments. Confirm business criticality, geography, workload mix, peak-to-average ratio and contractual obligations before baselining.

## Capacity model
Estimate average/peak requests per second, payload sizes, concurrency, event rate, Kafka partition distribution, consumer lag, DB transaction rate, connection pools, storage growth and downstream quotas.

## Scaling strategy
- Stateless replicas behind approved ingress/load balancing.
- HPA based on CPU/memory and suitable application metrics.
- Kafka partitions aligned with ordering key and consumer parallelism.
- Database indexes, query plans, bounded pools and read replicas where appropriate.
- Back-pressure, bounded queues, admission control and tenant quotas.

## Resilience
Define SLIs/SLOs for availability, latency, correctness and freshness. Establish RTO/RPO through business impact analysis and recovery exercises. Multi-AZ is not multi-region DR.
