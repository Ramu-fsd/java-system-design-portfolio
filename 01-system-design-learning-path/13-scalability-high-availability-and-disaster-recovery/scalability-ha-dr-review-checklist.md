# Scalability, High Availability and DR — Review Checklist

Use **Yes / No / N/A** and record evidence, risk, owner, and remediation date. Numeric objectives are illustrative until formally agreed.

## 1. Workload and capacity
- [ ] Average, peak, burst, and growth demand are documented.
- [ ] Throughput, concurrency, payload sizes, and latency objectives are known.
- [ ] Little's Law and measured service capacity inform estimates.
- [ ] Load, stress, spike, and soak tests cover realistic workflows.
- [ ] Bottlenecks across API, application, database, Kafka, Redis, and external dependencies are measured.
- [ ] Capacity headroom includes deployment and failure scenarios.
- [ ] Scaling the application tier will not overwhelm downstream systems.

## 2. Scaling architecture
- [ ] Vertical versus horizontal scaling trade-offs are documented.
- [ ] Stateless services do not depend on local memory for durable business state.
- [ ] Session, cache, and shared state behavior is designed.
- [ ] Load-balancer health checks and connection draining are configured.
- [ ] HPA metrics, minimum/maximum replicas, and stabilization are validated.
- [ ] Cluster autoscaling behavior and node capacity are understood.
- [ ] Scale-in and pod termination preserve in-flight work.

## 3. High availability and failure domains
- [ ] Critical components are distributed across appropriate failure domains.
- [ ] Loss of one AZ has been capacity-tested.
- [ ] Database, Kafka, cache, DNS, identity, and network dependencies are included.
- [ ] No undocumented single points of failure remain.
- [ ] Pod disruption, node maintenance, and rolling updates are tested.
- [ ] Dependency degradation and graceful service behavior are defined.

## 4. Multi-region strategy
- [ ] Active-active or active-passive choice has a documented rationale.
- [ ] Write ownership and authoritative data location are explicit.
- [ ] Replication mode, lag, and consistency guarantees are understood.
- [ ] Split-brain prevention/fencing is designed.
- [ ] Traffic-shift behavior, DNS caching, and client retries are considered.
- [ ] Failover and failback runbooks are tested.
- [ ] Cross-region dependencies and external service reachability are validated.

## 5. RTO, RPO, backup, and restore
- [ ] RTO and RPO are agreed for each critical business capability.
- [ ] Recovery strategy matches the required objectives.
- [ ] Backup frequency, retention, encryption, and access controls are defined.
- [ ] Immutable/offline or protected backup copies are considered.
- [ ] Point-in-time recovery is configured where required.
- [ ] Restore tests demonstrate that backups are usable.
- [ ] Recovery time and actual data-loss window are measured.
- [ ] Application-consistent recovery dependencies are documented.

## 6. Database and messaging recovery
- [ ] Database failover prevents concurrent writers.
- [ ] Replica freshness and promotion eligibility are checked.
- [ ] Connection-pool and client reconnection behavior is safe.
- [ ] Kafka replication, offsets, consumer restart, and replay are documented.
- [ ] Consumers are idempotent and duplicate handling is tested.
- [ ] In-flight and unknown-outcome transactions have a reconciliation path.
- [ ] Recovery restores redundancy after failover.

## 7. Financial correctness
- [ ] Payment acceptance is distinct from final settlement.
- [ ] Idempotency protects retries and replay.
- [ ] Ledger write ownership and ordering are explicit.
- [ ] External-rail status can be queried or reconciled after timeouts.
- [ ] Duplicate, missing, and delayed events are detectable.
- [ ] Business reconciliation is part of DR exit criteria.
- [ ] Recovery cannot silently lose or double-post financial transactions.

## 8. Testing and governance
- [ ] DR exercises have scope, hypothesis, safety controls, and abort criteria.
- [ ] Measured RTO/RPO meet approved targets.
- [ ] Failover and failback have named owners and approvals.
- [ ] Evidence and lessons learned are recorded.
- [ ] Corrective actions have owners and due dates.
- [ ] Architecture, runbooks, and dependency maps are updated after changes.

## Review record

| Field | Value |
|---|---|
| System / capability | |
| Region(s) | |
| Reviewer | |
| Review date | |
| Availability target | |
| RTO / RPO | |
| Critical single points of failure | |
| DR test date / result | |
| Go-live decision / conditions | |
