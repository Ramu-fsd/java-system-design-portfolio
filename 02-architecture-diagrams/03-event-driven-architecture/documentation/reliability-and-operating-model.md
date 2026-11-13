# Reliability and Operating Model

## Failure scenarios to design explicitly
| Failure | Expected control |
|---|---|
| Producer commits DB but crashes before publish | Transactional outbox / CDC |
| Consumer processes then crashes before offset commit | Idempotent consumer / inbox deduplication |
| Poison event | Bounded retry, DLQ, alert, controlled replay |
| Broker node/AZ failure | Replication, min ISR, producer acknowledgements |
| Consumer lag grows | Scale within downstream capacity; investigate hot partitions |
| Schema incompatible | CI contract checks and registry compatibility |
| Duplicate/out-of-order event | Event ID deduplication and aggregate version validation |
| Downstream API unavailable | Circuit breaker, bounded retry, queue-based decoupling |

## Security controls
- TLS in transit; mTLS where service identity and platform support require it.
- SASL/OAuth or approved workload identity; least-privilege topic ACLs.
- Encrypt disks and backups; rotate credentials through approved secret management.
- Classify event data; tokenize or omit sensitive fields.
- Audit schema changes, ACL changes, replay actions, and administrative operations.

## SLO examples (illustrative only)
- Event publication success rate: 99.9% over a defined window.
- Consumer processing latency: p95/p99 measured by event class.
- Business completion time: measured from command acceptance to terminal business state.
- DLQ: no unowned or unreviewed critical messages.
- Recovery: RTO/RPO agreed with business and validated through failure exercises.

## Capacity and scaling
- Estimate events/sec, average and peak payload size, retention, replication overhead, and consumer fan-out.
- Partition count is constrained by ordering keys, consumer parallelism, broker capacity, and operational cost.
- Scale consumers only when partitions and downstream DB/API capacity permit.
- Monitor lag per partition, not only group aggregate.
- Backpressure and admission control are safer than unbounded retries.

## Runbook essentials
1. Identify impacted topics, partitions, consumer groups, and business aggregates.
2. Determine whether events are delayed, duplicated, rejected, or missing.
3. Check broker health, ISR, consumer lag, rebalance, DLQ, schema errors, and downstream dependencies.
4. Pause/limit consumption only with an approved business-impact assessment.
5. Replay from a known offset or DLQ only after idempotency and side-effect controls are confirmed.
6. Reconcile business state after recovery.
