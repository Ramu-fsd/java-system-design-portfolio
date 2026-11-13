# Enterprise Data Architecture

A domain-oriented enterprise data architecture covering operational systems, data ownership, governance, integration, analytical platforms and data lifecycle.

## Included assets
- `diagrams/high-level-data-architecture.drawio` — editable system and data-boundary view.
- `diagrams/data-flow-and-component-view.drawio` — editable component/data-flow view.
- `mermaid/high-level-data-architecture.mmd` — text-based architecture.
- `mermaid/critical-data-flow.mmd` — sequence or data lifecycle flow.
- `documentation/` — overview, data model, governance, NFRs, operations and ADRs.

## Architecture summary
Business domains own their operational data and publish governed data products through APIs, events or CDC. A shared integration and governance layer manages contracts, catalog, lineage, quality and access. Analytical consumers use curated lakehouse/warehouse datasets rather than querying operational databases directly.

## Key principle
Define data ownership by domain, distinguish operational systems of record from analytical copies, and make lineage, quality, classification and access controls explicit.
