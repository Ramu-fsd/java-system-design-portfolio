# Banking Active-Passive Disaster Recovery

A banking DR architecture with a primary region, standby recovery region, data replication, controlled failover, transaction reconciliation and tested RTO/RPO objectives.

## Included assets
- `diagrams/high-level-ha-dr-architecture.drawio` — editable topology and recovery boundary view.
- `diagrams/failover-and-recovery-flow.drawio` — editable failure/recovery flow.
- `mermaid/high-level-ha-dr-architecture.mmd` — text-based architecture.
- `mermaid/failover-or-recovery-sequence.mmd` — sequence view.
- `documentation/` — overview, RTO/RPO, resilience, security, operations, testing and ADRs.

## Architecture summary
The primary region serves production traffic and replicates data to a standby region using service-specific mechanisms. Health and replication lag are monitored. During a declared regional disaster, incident command validates data state and recovery readiness, promotes the standby data tier, brings up application capacity, validates dependencies and changes traffic routing. Business reconciliation follows before full service restoration.

## Key principle
Define RPO and RTO per business capability and data store. Replication is not the same as backup, and failover is not complete until data integrity and business operations are validated.
