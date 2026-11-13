# 10 — High Availability and Disaster Recovery

A Solution Architect portfolio covering enterprise HA, banking active-passive DR, multi-region active-active, application resilience, and backup/recovery/business continuity.

## Case studies
- [Enterprise High Availability Architecture](./01-enterprise-high-availability/README.md)
- [Banking Active-Passive Disaster Recovery](./02-banking-active-passive-disaster-recovery/README.md)
- [Multi-Region Active-Active Architecture](./03-multi-region-active-active/README.md)
- [Resilience and Fault Tolerance](./04-resilience-and-fault-tolerance/README.md)
- [Backup, Recovery and Business Continuity](./05-backup-recovery-business-continuity/README.md)

## Portfolio guidance
- Open `.drawio` files in diagrams.net to edit them.
- Preview `.mmd` files in GitHub or a Mermaid-compatible editor.
- RTO/RPO values must be agreed with business, risk, data and platform owners; no universal targets are assumed.
- These are architecture reference case studies, not deployable production DR configurations.

## Core principles
- Design for failure of zones, regions, dependencies, identities and operational control planes.
- Distinguish high availability, disaster recovery, backup and business continuity.
- Measure replication lag and validate data integrity during recovery.
- Avoid uncontrolled multi-writer financial data designs.
- Exercise failover and restore procedures regularly with evidence and accountable owners.
