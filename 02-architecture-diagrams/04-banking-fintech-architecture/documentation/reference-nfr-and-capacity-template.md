# Reference NFR and Capacity Planning Template

Do not copy illustrative values into a production SLA without business approval and test evidence.

## Workload profile
- Average / peak TPS by business operation:
- Daily and seasonal volume:
- Burst duration and concurrency:
- Read/write ratio:
- Payload sizes and fan-out:
- Geographic distribution:
- Batch / end-of-day windows:

## Performance
- API p50 / p95 / p99 latency:
- Database transaction latency:
- Payment authorization decision latency:
- Event publish-to-consume latency:
- Batch completion window:
- Maximum queue / consumer lag:

## Availability and recovery
- Service availability objective:
- Business service availability objective:
- RTO and RPO by capability:
- Multi-AZ and regional failover design:
- Dependency degradation behavior:
- Recovery and reconciliation steps:

## Security and data
- Data classification and retention:
- Authentication and authorization:
- Encryption in transit / at rest:
- Key and secret rotation:
- Audit completeness and access:
- Data deletion / masking obligations:

## Capacity controls
- DB connection pool and query budgets:
- Kafka partitions, replication and consumer capacity:
- Cache hit ratio and eviction behavior:
- Autoscaling signals and maximum replicas:
- Downstream quotas and rate limits:
- Load, soak, spike and failover test evidence:
