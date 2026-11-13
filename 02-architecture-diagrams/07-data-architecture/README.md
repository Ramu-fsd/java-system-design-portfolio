# 07 — Data Architecture

A solution-architect portfolio covering enterprise data architecture, banking ledger data, real-time streaming, lakehouse analytics and polyglot persistence.

## Case studies
- [Enterprise Data Architecture](./01-enterprise-data-architecture/README.md)
- [Banking Transaction and Ledger Data Architecture](./02-banking-transaction-ledger-data/README.md)
- [Real-Time Data Streaming Architecture](./03-real-time-data-streaming/README.md)
- [Data Lakehouse and Analytics Architecture](./04-data-lakehouse-analytics/README.md)
- [Polyglot Persistence Architecture](./05-polyglot-persistence-architecture/README.md)

## Portfolio guidance
- Open `.drawio` files in diagrams.net for editing.
- Preview `.mmd` files in GitHub or a Mermaid-compatible editor.
- Treat capacity values and service choices as reference examples; validate with workload measurements, governance, security and platform constraints.
- These are architecture reference case studies, not runnable production applications or deployable infrastructure.

## Core principles
- Establish a clear system of record and data owner for every critical entity.
- Separate OLTP, streaming integration and analytical workloads.
- Govern schemas, quality, lineage, classification, retention and access.
- Use idempotency, reconciliation and replay-safe processing for distributed data flows.
- Treat caches, replicas and analytical projections as derived data unless explicitly designated otherwise.
