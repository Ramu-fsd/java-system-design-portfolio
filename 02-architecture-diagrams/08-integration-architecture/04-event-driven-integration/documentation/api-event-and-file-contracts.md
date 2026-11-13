# API, Event and File Contracts — Event-Driven Integration

## Contract inventory
For each integration record:
- Provider, consumer, business purpose and accountable owners.
- Protocol, endpoint/topic/file channel and environment.
- Authentication, authorization, encryption and network path.
- Schema, field meaning, identifiers, units, timestamps and optionality.
- Versioning, compatibility, deprecation and change notification.
- SLA, rate/volume limits, timeout, retry and error mapping.

## API contract guidance
Use explicit resource semantics, stable error models, pagination, idempotency for retryable commands and backward-compatible evolution. Avoid leaking internal database structures.

## Event contract guidance
Define event name, business meaning, producer, key, schema, timestamp semantics, correlation/causation identifiers and compatibility policy. Ordering is only guaranteed within the same Kafka partition.

## File contract guidance
Define naming convention, encryption, checksum, manifest/control totals, encoding, delimiter, schema version, arrival window, duplicate policy, partial-file detection, acknowledgement and archive/retention rules.

## Domain note
Kafka ordering is per partition. At-least-once delivery is a practical baseline; idempotency, replay and reconciliation are essential. Exactly-once features do not create a universal transaction across independent systems.
