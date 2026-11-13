# Trading and Market Data Events — Reliability and Failure Handling

## Delivery model
Assume at-least-once delivery. A consumer can process a record and crash before committing its offset, so duplicates are normal. Use a durable event ID and idempotent state transitions.

## Required patterns
- Transactional outbox or CDC for database-to-broker publication.
- Inbox/deduplication for consumers with non-idempotent side effects.
- Bounded exponential backoff with jitter for transient errors.
- Dead-letter topic with ownership, alerting, retention, and controlled replay.
- Aggregate version checks for duplicate or out-of-order events.
- Correlation IDs and trace context across asynchronous hops.

## Domain failure considerations
Partitioning by instrument supports per-instrument order but can create hot keys. Define timestamp semantics, sequence numbers, late/out-of-order handling, feed-gap detection, and replay boundaries. Do not claim Kafka is a hard real-time exchange matching engine.

## Recovery procedure
1. Identify affected topic, partition, consumer group, aggregate IDs, and time range.
2. Determine whether the issue is producer-side, broker-side, schema-related, consumer-side, or downstream.
3. Stop or throttle only the impacted flow when safe; preserve evidence and offsets.
4. Correct the root cause, then replay from a known offset or DLQ using idempotent handlers.
5. Reconcile business state with authoritative records before declaring recovery.
