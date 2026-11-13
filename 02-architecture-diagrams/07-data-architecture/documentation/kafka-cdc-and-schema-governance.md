# Kafka, CDC and Schema Governance

## Ingestion patterns
- Transactional outbox: commit business state and outbox row in one database transaction; publish asynchronously.
- CDC: capture committed database changes; govern connector permissions, snapshots, offsets and schema evolution.
- Direct event publication: use only when consistency between database commit and publish is safely handled.

## Kafka design
Choose message keys based on the entity whose ordering matters. Kafka preserves order within a partition, not across a topic. Consumer parallelism is bounded by partition count. Plan retention, replication, ISR, quotas, compaction and replay requirements.

## Delivery semantics
Assume at-least-once delivery in typical distributed integrations. Make consumers idempotent, use deduplication keys, bounded retries and DLQ/quarantine. Exactly-once features have defined boundaries and do not automatically create atomic transactions across an independent database and broker.

## Schema governance
Use a schema registry and compatibility policy. Test producer/consumer compatibility in CI. Define subject naming, ownership, versioning, default values, optionality, deprecation and replay compatibility.
