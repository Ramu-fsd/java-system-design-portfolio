# Cloud Observability, Cost and NFR Planning

## Observability
Collect metrics, logs, traces and security events with consistent service, environment, region, version, correlation and business identifiers. Monitor both infrastructure health and user/business outcomes.

## Useful signals
- Availability, latency p50/p95/p99, error rate and saturation.
- ALB target health, request count, target response time and 4xx/5xx.
- API Gateway throttles, integration latency and authorization failures.
- RDS connections, CPU, storage, replication lag and slow queries.
- Kafka lag and broker health; ROSA node/pod health and workload saturation.
- Lambda concurrency, throttles, duration and errors.
- Backup completion, restore tests and DR readiness.

## NFR definition
For each service, define workload profile, throughput, latency, availability, RTO/RPO, retention, security, recovery, support hours and dependency budgets. Distinguish service-level metrics from end-to-end business workflow objectives.

## Cost architecture
Track compute, storage, data transfer, NAT, logs, backups, support, licenses and idle capacity. Apply tags, budgets, anomaly alerts, rightsizing, autoscaling and storage lifecycle policies. Avoid optimizing cost by weakening required resilience or security.

## DR
Multi-AZ improves availability within a region; it does not prove regional disaster recovery. Define data replication, failover authority, DNS/client behavior, recovery ordering, reconciliation and regular exercises.
