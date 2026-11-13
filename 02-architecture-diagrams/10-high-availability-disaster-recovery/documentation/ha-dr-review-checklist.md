# HA/DR Architecture Review Checklist

## Business objectives
- [ ] BIA identifies critical processes, dependencies and impact.
- [ ] RTO/RPO are approved per capability and data store.
- [ ] Manual workarounds and communication plans exist.

## Architecture
- [ ] Failure domains and single points of failure are identified.
- [ ] Multi-AZ and regional DR scope are clearly distinguished.
- [ ] DNS, identity, network, keys, secrets and external dependencies are included.
- [ ] Data ownership, replication lag and split-brain controls are explicit.

## Data integrity
- [ ] Backups are isolated, encrypted and restore-tested.
- [ ] Ledger/transaction integrity and reconciliation are defined.
- [ ] Kafka offsets, schemas, retention and replay strategy are covered.

## Operations
- [ ] Incident command and recovery approvals are defined.
- [ ] Failover, failback and restore runbooks are tested.
- [ ] Monitoring captures replication lag and recovery progress.
- [ ] Exercise findings have owners and retest dates.
