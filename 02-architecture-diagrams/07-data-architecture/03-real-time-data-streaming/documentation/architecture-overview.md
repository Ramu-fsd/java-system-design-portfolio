# Architecture Overview — Real-Time Data Streaming Architecture

## Objective
A streaming data platform using Kafka, schema governance, CDC, stream processing, replay, idempotency and governed downstream data products.

## End-to-end flow
Operational databases publish changes through an outbox or CDC connector. Producers serialize governed events using an agreed schema and publish to Kafka topics with domain-appropriate keys. Consumers validate, process idempotently, manage retries/DLQ and publish derived events or analytical records.

## Main building blocks
- Domain-owned operational services and authoritative stores.
- API/event integration and schema contract governance.
- Data ingestion, validation, transformation and serving layers.
- Metadata catalog, lineage, quality and policy enforcement.
- Observability, reconciliation and operational support.

## Design boundaries
Document producers, consumers, ownership, allowed access paths, consistency expectations, retention and failure behavior. Avoid coupling consumers to another service's private database schema.
