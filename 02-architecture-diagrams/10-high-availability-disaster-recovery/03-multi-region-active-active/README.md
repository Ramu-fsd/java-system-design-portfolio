# Multi-Region Active-Active Architecture

A multi-region architecture for selected workloads requiring concurrent regional traffic, with explicit data ownership, routing, consistency, conflict handling and regional isolation.

## Included assets
- `diagrams/high-level-ha-dr-architecture.drawio` — editable topology and recovery boundary view.
- `diagrams/failover-and-recovery-flow.drawio` — editable failure/recovery flow.
- `mermaid/high-level-ha-dr-architecture.mmd` — text-based architecture.
- `mermaid/failover-or-recovery-sequence.mmd` — sequence view.
- `documentation/` — overview, RTO/RPO, resilience, security, operations, testing and ADRs.

## Architecture summary
Global traffic management routes users to healthy regions. Each region runs independently deployable application capacity and local dependencies. Data is partitioned or assigned clear write ownership where possible; cross-region replication supports read needs and recovery. Regional isolation prevents a degraded region from cascading into healthy regions.

## Key principle
Active-active is not a blanket choice for all data. Financial ledger writes need a clear consistency and ownership strategy; avoid dual-writable authoritative ledgers without a rigorously designed conflict model.
