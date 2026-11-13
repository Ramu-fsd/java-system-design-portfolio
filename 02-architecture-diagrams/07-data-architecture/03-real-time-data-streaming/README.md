# Real-Time Data Streaming Architecture

A streaming data platform using Kafka, schema governance, CDC, stream processing, replay, idempotency and governed downstream data products.

## Included assets
- `diagrams/high-level-data-architecture.drawio` — editable system and data-boundary view.
- `diagrams/data-flow-and-component-view.drawio` — editable component/data-flow view.
- `mermaid/high-level-data-architecture.mmd` — text-based architecture.
- `mermaid/critical-data-flow.mmd` — sequence or data lifecycle flow.
- `documentation/` — overview, data model, governance, NFRs, operations and ADRs.

## Architecture summary
Operational databases publish changes through an outbox or CDC connector. Producers serialize governed events using an agreed schema and publish to Kafka topics with domain-appropriate keys. Consumers validate, process idempotently, manage retries/DLQ and publish derived events or analytical records.

## Key principle
Kafka ordering is per partition. Design keys around the entity whose order matters, plan partition growth and consumer parallelism, and do not claim end-to-end exactly-once across independent databases and brokers.
