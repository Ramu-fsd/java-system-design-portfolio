# Architecture Overview — Event-Driven Integration

## Objective
An asynchronous integration architecture using Kafka, schema governance, transactional outbox/CDC, idempotent consumers, retries, dead-letter handling and replay.

## End-to-end integration flow
A producer commits business state and an outbox record atomically. CDC or a relay publishes the event to Kafka using a domain-appropriate key and governed schema. Consumers process idempotently, use bounded retries, quarantine poison messages and expose lag and failure metrics.

## Integration building blocks
- Consumer/channel and provider/domain services.
- API gateway, ingress, adapter or orchestration layer as appropriate.
- REST/JSON, SOAP/XML, event streams or managed file transfer contracts.
- Identity provider, token validation, workload identity and TLS/mTLS.
- Correlation IDs, distributed tracing, audit and operational dashboards.

## Boundaries and ownership
Document the system of record, contract owner, consumer/provider responsibilities, data classification, trust boundary, timeout budget and failure semantics for every integration.
