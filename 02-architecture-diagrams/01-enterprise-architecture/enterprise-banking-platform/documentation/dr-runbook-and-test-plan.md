# Disaster Recovery Runbook and Test Plan

## 1. Preconditions

- Current BIA, approved RTO/RPO and service tier.
- Named incident commander and DR approvers.
- Current dependency map and recovery order.
- Tested backups and replication monitoring.
- Recovery-region quotas, compute, storage and network available.
- Application images, manifests, secrets and certificates recoverable.
- Database, Kafka, DNS, identity and partner runbooks current.

## 2. Activation checklist

1. Declare incident and record decision timestamp.
2. Confirm primary-region status and scope of impairment.
3. Stop or fence primary writes where required.
4. Record database and Kafka replication positions/lag.
5. Confirm approved recovery point and expected data-loss exposure.
6. Recover/promote database services in documented order.
7. Recover Kafka topics, schemas, offsets and consumers per strategy.
8. Activate ROSA workloads, ingress, secrets and certificates.
9. Validate service health, authentication and downstream connectivity.
10. Run synthetic critical journeys in a controlled mode.
11. Reconcile ledger, transfer, outbox and event state.
12. Obtain business and technical approval.
13. Switch traffic and monitor closely.
14. Record achieved RTO/RPO and unresolved risks.

## 3. Recovery validation gates

Do not open normal customer writes until:
- Primary region is fenced against split-brain writes.
- Database role and recovery point are confirmed.
- Ledger invariants and reconciliation checks pass.
- Idempotency state is available.
- Outbox/event recovery is understood.
- Kafka consumers are operating without uncontrolled duplicate side effects.
- Authentication, authorization, certificates and audit paths work.
- Critical customer journeys pass.

## 4. Failback principles

Failback is a separate controlled change, not an automatic reverse DNS switch.
- Stabilize the recovery region first.
- Rebuild or resynchronize the original region from the current authoritative region.
- Confirm data replication is caught up and consistent.
- Plan write freeze or controlled switchover where needed.
- Fence the current writer before promoting the destination.
- Validate ledger and event consistency.
- Switch traffic in stages and monitor.
- Keep a rollback plan and record final recovery metrics.

## 5. DR exercise record template

| Field | Record |
|---|---|
| Exercise ID / date | |
| Scenario | |
| Services in scope | |
| Approved RTO / RPO | |
| Actual RTO / RPO | |
| Last known durable commit | |
| Database lag / recovery point | |
| Kafka lag / replay point | |
| Ledger reconciliation result | |
| Customer journey test result | |
| Manual steps / delays | |
| Findings and severity | |
| Action owner / due date | |
| Approvers | |

## 6. Suggested annual exercise portfolio

- Quarterly: backup restore and selected service recovery.
- Semi-annually: database failover and Kafka recovery exercise.
- Annually: regional DR exercise including traffic switch and failback.
- After material architecture changes: targeted revalidation.

Frequency must follow enterprise policy, regulatory obligations and service criticality.
