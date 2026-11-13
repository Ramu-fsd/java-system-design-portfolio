# Banking Transaction and Ledger Data Architecture

A financial data architecture for account balances, transaction posting, immutable journal entries, reconciliation, audit and downstream reporting.

## Included assets
- `diagrams/high-level-data-architecture.drawio` — editable system and data-boundary view.
- `diagrams/data-flow-and-component-view.drawio` — editable component/data-flow view.
- `mermaid/high-level-data-architecture.mmd` — text-based architecture.
- `mermaid/critical-data-flow.mmd` — sequence or data lifecycle flow.
- `documentation/` — overview, data model, governance, NFRs, operations and ADRs.

## Architecture summary
A transaction command is validated and authorized, then posted through a ledger boundary using an atomic database transaction. Journal entries are immutable; corrections use compensating entries. An outbox publishes committed events for downstream statements, notifications, fraud analytics and reconciliation.

## Key principle
The ledger is the authoritative record for booked balances. Do not derive financial truth from caches, event projections or asynchronously updated reporting stores.
