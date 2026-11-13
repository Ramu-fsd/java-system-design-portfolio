# Resilience and Disaster Recovery Architecture

## 1. Purpose and scope

This reference design describes resilience for an enterprise banking platform using Java 21, Spring Boot, Kafka/Confluent, Redis, PostgreSQL/Oracle and OpenShift on AWS (ROSA).

It separates:
- **High availability (HA):** withstand component, node or Availability Zone failure within a region.
- **Disaster recovery (DR):** restore service after a regional or wider disruption.
- **Resilience:** continue safely under partial dependency failure, overload, retries and degraded conditions.

A multi-AZ design is not automatically multi-region DR. A backup is not a DR capability until restore, recovery and business validation have been tested.

## 2. Recovery objectives

- **RTO (Recovery Time Objective):** maximum acceptable time to restore a service after disruption.
- **RPO (Recovery Point Objective):** maximum acceptable data loss measured in time.

RTO/RPO must be set by business impact analysis (BIA), product criticality, legal/regulatory obligations, dependencies and cost. Do not choose them solely from what a cloud service can technically provide.

### Illustrative service tiers — not approved targets

| Tier | Example capability | Illustrative RTO | Illustrative RPO |
|---|---|---:|---:|
| Tier 0 | Ledger posting and critical transfer state | 15–30 minutes | Near-zero / business-approved |
| Tier 1 | Customer account and payment APIs | 30–60 minutes | Minutes, subject to consistency design |
| Tier 2 | Notifications and non-critical enrichment | 4 hours | Up to 1 hour |
| Tier 3 | Historical analytics / reporting | 24 hours | Up to 24 hours |

These are discussion examples only. In particular, a near-zero RPO for ledger data requires a carefully engineered replication and commit-acknowledgment strategy; it cannot be assumed from enabling replication.

## 3. Regional topology options

### Backup and restore
- Lowest standing infrastructure cost.
- Recovery requires infrastructure provisioning, restore and application deployment.
- Longer RTO; RPO depends on backup frequency and transaction log/WAL archival.
- Restore time and data integrity must be tested.

### Pilot light
- Core data and foundational services are replicated or recoverable.
- Application capacity is minimal until activation.
- Faster than backup/restore, but requires scale-out and dependency activation.

### Warm standby
- A reduced but functional environment runs in the recovery region.
- Data replication or frequent restore points are maintained.
- Faster activation than pilot light, with ongoing infrastructure cost.
- The example diagram uses this model.

### Active-active
- Both regions serve traffic concurrently.
- Requires explicit conflict handling, data ownership, global routing, session behavior and consistency design.
- Financial writes are especially difficult: avoid dual-writer ledger designs unless the data architecture explicitly proves safe ownership and conflict-free posting.
- Active-active is not simply two copies of the same application.

## 4. Multi-AZ high availability

Within each AWS region:
- Spread ROSA worker capacity and critical pods across AZs.
- Use topology spread constraints, anti-affinity where appropriate and PodDisruptionBudgets.
- Keep ingress and load-balancing paths redundant.
- Use managed database HA/failover capabilities supported by the selected engine and deployment.
- Ensure Kafka broker placement and replication satisfy the failure model.
- Keep Redis topology and persistence/replication policy aligned to its cache role.
- Test node drain, node loss and AZ impairment.

Multi-AZ does not protect against regional failure, region-wide control-plane dependencies, accidental deletion or logical corruption.

## 5. Database recovery

For PostgreSQL:
- Define base backup, WAL archiving, retention, encryption and off-region copy.
- Decide between asynchronous and synchronous replication based on latency, availability and RPO.
- Monitor replication lag and archive continuity.
- Test point-in-time recovery to a known timestamp.
- Define promotion, fencing and split-brain prevention.
- Reconcile ledger balances and transaction state before opening writes.

For Oracle or an existing core banking system:
- Use the enterprise-approved Oracle HA/DR pattern (for example, Data Guard where applicable).
- Confirm application connection redirection, role transition, lag monitoring and failback procedures.
- Treat the authoritative system of record as explicit. Do not create two competing financial authorities.

## 6. Kafka recovery

Choose a deliberate regional strategy:
- Replicate approved topics using an enterprise-supported replication approach, or
- Rebuild/replay from a durable source/outbox where business semantics permit.

Document:
- Topic allowlist, schemas and compatibility policy.
- Consumer group offset strategy and recovery-point expectations.
- Ordering and partition-key requirements.
- Replication lag monitoring.
- Duplicate handling and idempotent consumers.
- Retention and replay safety.
- DLQ transfer and replay approvals.

Do not assume consumer offsets, transactions or exactly-once semantics automatically transfer across regions. Validate the selected replication product and topology.

## 7. Financial correctness during failover

- The ledger remains the authoritative financial record.
- Use immutable ledger entries and compensating entries; do not edit historical postings.
- Use durable idempotency keys and unique constraints.
- Use an outbox for database-to-Kafka publication.
- Consumers must tolerate duplicate delivery.
- Fence the failed primary before enabling writes in the recovery region.
- Establish the last durable commit point and assess replication lag.
- Reconcile account balances, transfer states, outbox records and downstream postings.
- Do not replay ambiguous transfers until their durable state is established.

A successful health check does not prove financial correctness. Business reconciliation is a required DR gate.

## 8. Application and platform recovery

- Store infrastructure as code and versioned deployment manifests.
- Keep container images in an approved registry accessible to the recovery region.
- Replicate or securely recover secrets and certificates through approved Vault/KMS/PKI procedures.
- Validate DNS, certificates, identity provider reachability, firewall rules and partner connectivity.
- Verify ROSA quotas, worker capacity, routes, storage classes and autoscaling.
- Deploy compatible application and database versions.
- Use synthetic checks before customer traffic is enabled.

## 9. Failover governance

A regional failover must have:
1. Incident commander and authorized business/technology decision-makers.
2. Defined declaration criteria and evidence.
3. Primary-region fencing to prevent split brain.
4. Approved recovery point and data-loss assessment.
5. Ordered dependency recovery.
6. Technical health checks and business reconciliation.
7. Traffic-switch approval.
8. Customer/stakeholder communications.
9. Monitoring and controlled failback plan.

DNS TTL alone does not determine failover time. Resolver caching, health-check detection, client behavior, connection reuse and application retry behavior all affect traffic movement.

## 10. DR testing

Run progressively:
- Tabletop exercise.
- Backup restore and point-in-time recovery.
- Single-node and single-AZ failure.
- Database failover.
- Kafka broker and consumer recovery.
- Regional service activation without customer traffic.
- Controlled regional failover.
- Failback and reconciliation exercise.

Record achieved RTO/RPO, replication lag, data validation, manual steps, decision delays, defects and remediation owners. A DR plan is not proven until exercises demonstrate it.
