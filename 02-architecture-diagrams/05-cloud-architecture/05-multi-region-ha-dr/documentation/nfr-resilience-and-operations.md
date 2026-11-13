# NFR, Resilience and Operations

## NFRs
Define peak and sustained TPS, concurrency, p95/p99 latency, availability, RTO/RPO, retention, recovery sequence, data durability and support model.

## Resilience
- Use health checks and multi-AZ placement where supported.
- Apply bounded retries, timeouts, circuit breakers and bulkheads.
- Use queues to absorb bursts, with DLQs and replay controls.
- Autoscale within downstream DB, broker and quota limits.
- Test backups by restoring them; test DR through measured exercises.
- Distinguish AZ resilience from regional DR.

## Observability
Track request rate, errors, latency, saturation, dependency health, queue depth/lag, deployment version, security events and business outcomes. Propagate trace and correlation IDs.

## Domain-specific caution
Choose active-passive or active-active per business capability and data consistency. Financial writes require explicit ownership and conflict prevention; do not casually make two regions independently writable for the same ledger.

## Runbooks
Document alert thresholds, owner, diagnostic commands, traffic controls, rollback/failover approvals, recovery validation and post-incident reconciliation.
