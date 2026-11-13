# Kafka Messaging and Reliability Reference

## Topic and key design
Choose keys around the entity requiring ordered processing. Ordering is per partition. Check skew and hot keys, partition count, retention, replication, ISR and consumer parallelism.

## Delivery and processing
Design for at-least-once delivery. Consumers should persist deduplication/idempotency state with business effects where possible. Use bounded retries, retry topics or controlled backoff, DLQ/quarantine and audited replay.

## Database consistency
Use transactional outbox or CDC to avoid a dual-write gap between a database commit and event publication. Kafka transactions have a defined scope; they do not automatically make an unrelated external database transaction atomic.

## Schema evolution
Govern schemas through a registry and compatibility policy. Automate compatibility checks and consumer contract tests in CI.
