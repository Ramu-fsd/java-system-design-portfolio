# E-commerce Order Lifecycle Events — Security, NFRs and Operations

## Security
- TLS for broker and client connections; mTLS where approved workload identity requires it.
- Least-privilege topic ACLs and service identities.
- Secrets held in an approved secret manager and rotated.
- Data classification, payload minimization, encryption at rest, and retention controls.
- Audit administrative actions, schema changes, ACL changes, and replay operations.

## NFRs to define
- Peak and sustained events/sec; payload size distribution; burst duration.
- Publish-to-consume latency (p50/p95/p99) by event class.
- Business workflow completion time, not just broker acknowledgement latency.
- Availability, RTO/RPO, retention, replay horizon, and data-loss tolerance.
- Consumer lag thresholds and maximum tolerated backlog drain time.

## Operations
Monitor broker health, under-replicated partitions, ISR, produce/fetch errors, consumer lag by partition, processing latency, retry rate, DLQ depth, rebalances, schema failures, and downstream saturation.

## Capacity caveat
Consumer parallelism is limited by partition count and downstream capacity. Increasing consumer replicas cannot help beyond available partitions and can overload databases or APIs. Capacity targets must be established through load tests.
