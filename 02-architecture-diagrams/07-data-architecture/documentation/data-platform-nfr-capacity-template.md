# Data Platform NFR and Capacity Template

Capture these values with business and platform owners:

| Dimension | Questions |
|---|---|
| Volume | Average/peak records per second, daily volume, growth rate |
| Payload | Average and maximum event/file size |
| Latency | p50/p95/p99 ingest and query latency |
| Freshness | Maximum age of data for each consumer |
| Retention | Hot, warm, archive and legal retention periods |
| Availability | Service and data-product availability objective |
| Recovery | RPO, RTO, replay window and backup restore target |
| Consistency | Strong/eventual consistency and tolerated staleness |
| Quality | Completeness, validity, duplicate and reconciliation thresholds |
| Cost | Storage, compute, transfer and query budget |

Estimate capacity from measured workload distributions, peak factors, replication, indexes, retention and recovery headroom. Validate with load, soak, failover and restore tests; avoid presenting illustrative figures as guarantees.
