# Payment Gateway & Orchestration — Security, NFRs and Operations

## Security architecture
- Customer authentication and workforce identity are distinct from workload identity.
- Validate issuer, audience, expiry, scopes and authorization claims; enforce authorization in the owning service.
- Use TLS in transit, approved mTLS for service identity, encryption at rest and managed key rotation.
- Store secrets in Vault or the approved secret manager; never expose secrets in logs or events.
- Apply least-privilege access, data minimization, masking/tokenization and auditable privileged operations.
- Segment internet, DMZ, application, data and management trust zones.

## NFRs to quantify
- Peak TPS and concurrency by operation.
- p95/p99 latency for customer APIs and critical decision paths.
- Business completion time for asynchronous workflows.
- Availability, RTO/RPO, recovery sequence and degraded-mode behavior.
- Data retention, audit completeness and reconciliation windows.
- Downstream quotas, connection pools, Kafka lag and cache behavior.

## Operations
Monitor technical SLIs and business outcomes: accepted/rejected requests, pending/unknown transactions, posting failures, reconciliation breaks, partner timeouts, consumer lag, DLQ depth, database saturation and security events.

## Deployment and resilience
Deploy across availability zones with tested health checks, safe rollout/rollback, schema migration discipline and dependency-aware autoscaling. Multi-AZ does not itself prove regional DR; test restore, failover and reconciliation.
