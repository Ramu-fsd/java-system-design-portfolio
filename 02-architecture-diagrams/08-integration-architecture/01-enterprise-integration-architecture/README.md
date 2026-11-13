# Enterprise Integration Architecture

An enterprise integration reference architecture connecting domain services, packaged platforms, partners and data consumers through governed APIs, events and managed file exchange.

## Included assets
- `diagrams/high-level-integration-architecture.drawio` — editable context and integration-boundary view.
- `diagrams/component-and-message-flow.drawio` — editable component and interaction view.
- `mermaid/high-level-integration-architecture.mmd` — text-based architecture.
- `mermaid/critical-integration-flow.mmd` — sequence view.
- `documentation/` — overview, contracts, failure handling, security/NFRs and ADRs.

## Architecture summary
Consumers integrate through published APIs or domain events rather than direct database access. An integration platform applies routing, transformation, policy enforcement, observability and contract governance. Synchronous calls are reserved for immediate decisions; asynchronous events decouple workflows and absorb bursts.

## Key principle
Choose the interaction style from business coupling, latency, consistency and failure requirements. Avoid turning a central integration layer into a business-logic bottleneck.
