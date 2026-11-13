# Incident Management and Root Cause Analysis

## 1. Incident response roles

For a significant production incident, assign:
- Incident commander: coordinates response and decisions.
- Technical lead: directs diagnosis and mitigation.
- Communications lead: provides stakeholder/customer updates.
- Scribe: records timeline, decisions and evidence.
- Service owners: investigate specific components.

Small incidents may combine roles, but ownership must remain explicit.

## 2. Response lifecycle

1. Detect from alerts, synthetic checks, customer reports or business controls.
2. Triage impact, scope, severity and affected journeys.
3. Declare incident and establish roles/communication channel.
4. Stabilize: rollback, fail over, shed load, disable non-critical feature or apply a safe mitigation.
5. Validate recovery using customer journeys and business invariants.
6. Communicate resolution and monitor for recurrence.
7. Conduct a blameless review and track corrective actions.

## 3. Banking-specific diagnostic examples

### Fund transfer latency spike
- Check gateway latency and upstream timeout distribution.
- Inspect payment and ledger service p95/p99, CPU throttling and pod readiness.
- Check DB pool wait, slow queries, lock waits and deadlocks.
- Check Kafka outbox relay and consumer lag.
- Determine whether requests timed out before or after durable ledger commit.
- Do not blindly retry a transfer with a new idempotency key.
- Query transfer state using the original transfer reference and reconcile before replay.

### Kafka lag increase
- Identify affected topic, partitions and consumer group.
- Compare production rate, consumption rate, event age and partition skew.
- Check rebalance loops, downstream DB saturation, poison messages and retry amplification.
- Scale consumers only if partitions and downstream capacity permit.
- Use controlled pause, retry or DLQ policy; preserve ordering requirements.

### Database connection saturation
- Compare total configured pool maxima across replicas with database connection budget.
- Inspect connection acquisition wait, long transactions, locks and query latency.
- Reduce unnecessary concurrency or stop non-critical workloads before increasing pool sizes.
- Check for connection leaks and slow transaction boundaries.

## 4. Root cause analysis

A useful post-incident review includes:
- Customer and business impact.
- Detection time, response time and recovery time.
- Timeline with key events and decisions.
- Trigger, contributing conditions and systemic causes.
- Why existing controls did not prevent or detect the issue earlier.
- What worked and what made response harder.
- Corrective actions with owners, due dates and measurable completion criteria.

Avoid blame-focused language. Distinguish the trigger from deeper contributing conditions such as missing capacity headroom, unsafe retry behavior, insufficient observability or unclear ownership.

## 5. Operational readiness checklist

- Service owner and on-call rotation documented.
- Critical journey dashboards available.
- Alerts have runbooks and escalation paths.
- Rollback and feature-disable procedures tested.
- Dependency map and contact list current.
- Backup, restore and failover procedures tested.
- Financial reconciliation and duplicate detection available.
- Incident communication templates prepared.
