# Polyglot Persistence Architecture

A data-store selection and integration architecture using relational databases, key-value/document stores, caches and analytical stores based on access patterns and consistency needs.

## Included assets
- `diagrams/high-level-data-architecture.drawio` — editable system and data-boundary view.
- `diagrams/data-flow-and-component-view.drawio` — editable component/data-flow view.
- `mermaid/high-level-data-architecture.mmd` — text-based architecture.
- `mermaid/critical-data-flow.mmd` — sequence or data lifecycle flow.
- `documentation/` — overview, data model, governance, NFRs, operations and ADRs.

## Architecture summary
Services own their data stores and expose capabilities through APIs/events. PostgreSQL or Oracle supports relational transactions; DynamoDB supports access-pattern-driven key-value/document workloads; Redis accelerates suitable reads; Snowflake supports analytics. Replicas and caches are derived views, not competing sources of truth.

## Key principle
Choose a database from consistency, query, scale, latency, transaction, operational and recovery requirements—not technology fashion. Avoid shared database writes across service boundaries.
