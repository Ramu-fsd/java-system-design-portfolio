# Measurable Requirements Catalogue — Scalability and Capacity

Targets are examples for design exercises only; obtain business and risk approval before adopting them.

| ID | Requirement | Example measure | Evidence |
|---|---|---|---|
| NFR-01 | Availability | Eligible successful requests / total eligible requests | SLO dashboard |
| NFR-02 | Performance | p95/p99 for named API under stated load | Load-test report |
| NFR-03 | Capacity | Peak TPS, concurrency, payload and growth | Capacity test |
| NFR-04 | Resilience | Bounded timeout and recovery behavior | Fault-injection test |
| NFR-05 | Security | Approved identity, access, encryption and audit controls | Security assessment |
| NFR-06 | Recovery | Approved RTO/RPO per capability | DR exercise |
| NFR-07 | Operability | Actionable alerts and runbooks | Readiness review |

## Topic-specific requirements
- Estimate average and peak TPS, concurrency, payload sizes, data growth, retention, and seasonal peaks.
- Scale stateless application replicas horizontally, but validate database connection limits and downstream quotas.
- For Kafka, size partitions and consumers against throughput, ordering keys, processing time, and rebalancing behavior.
- Use admission control, bounded queues, backpressure, rate limits, and load shedding to protect critical paths.
- Capacity-plan the bottleneck, not just the application pods; include database IOPS, connection pools, cache memory, and network.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
