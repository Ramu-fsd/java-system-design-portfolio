# Event-Driven Integration

An asynchronous integration architecture using Kafka, schema governance, transactional outbox/CDC, idempotent consumers, retries, dead-letter handling and replay.

## Included assets
- `diagrams/high-level-integration-architecture.drawio` — editable context and integration-boundary view.
- `diagrams/component-and-message-flow.drawio` — editable component and interaction view.
- `mermaid/high-level-integration-architecture.mmd` — text-based architecture.
- `mermaid/critical-integration-flow.mmd` — sequence view.
- `documentation/` — overview, contracts, failure handling, security/NFRs and ADRs.

## Architecture summary
A producer commits business state and an outbox record atomically. CDC or a relay publishes the event to Kafka using a domain-appropriate key and governed schema. Consumers process idempotently, use bounded retries, quarantine poison messages and expose lag and failure metrics.

## Key principle
Kafka ordering is per partition. At-least-once delivery is a practical baseline; idempotency, replay and reconciliation are essential. Exactly-once features do not create a universal transaction across independent systems.
