# Legacy and Hybrid Integration

A controlled integration architecture bridging legacy systems, mainframe or SOAP interfaces, managed file transfer, cloud workloads and partner networks.

## Included assets
- `diagrams/high-level-integration-architecture.drawio` — editable context and integration-boundary view.
- `diagrams/component-and-message-flow.drawio` — editable component and interaction view.
- `mermaid/high-level-integration-architecture.mmd` — text-based architecture.
- `mermaid/critical-integration-flow.mmd` — sequence view.
- `documentation/` — overview, contracts, failure handling, security/NFRs and ADRs.

## Architecture summary
Legacy adapters isolate protocol and data-format differences. Managed connectivity and transfer controls secure the boundary. Canonical or anti-corruption layers translate legacy semantics into domain contracts. Modern services consume APIs or events without depending directly on legacy schemas.

## Key principle
Encapsulate legacy constraints behind adapters. Define ownership, file completeness, duplicate handling, ordering, replay, operational support and a realistic migration path.
