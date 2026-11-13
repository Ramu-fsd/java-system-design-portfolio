# 07 — Messaging and Event-Driven System Design

This module explains how to design asynchronous communication in distributed systems, with Kafka-based banking examples. It covers event contracts, delivery semantics, ordering, retries, dead-letter handling, outbox/inbox patterns, consumer scaling, and operational readiness.

The examples are architecture guidance. Exact broker guarantees and configuration behavior depend on the Kafka version, client, cluster configuration, and application implementation.

## Learning objectives

- Decide when to use synchronous APIs versus asynchronous messaging.
- Distinguish commands, events, and notifications.
- Design stable event schemas and compatibility rules.
- Understand at-most-once, at-least-once, and effectively-once processing.
- Handle ordering, duplicate delivery, retries, and poison messages.
- Apply transactional outbox and inbox/idempotent consumer patterns.
- Size partitions and consumer groups based on workload and ordering requirements.
- Monitor and operate event-driven systems.

## 1. Why event-driven architecture?

Use asynchronous messaging when:
- A workflow does not require every downstream action to finish before responding.
- Multiple consumers need to react to a business event.
- Services should be decoupled in deployment and runtime availability.
- Work needs buffering during traffic spikes.
- Events need replay or independent downstream projections.

Do not introduce messaging just to avoid designing service boundaries. Asynchronous workflows add eventual consistency, duplicate delivery, operational complexity, and harder debugging.

## 2. Commands, events, and notifications

- **Command:** asks a specific receiver to perform an action. Example: `InitiatePayment`.
- **Event:** records a fact that has already happened. Example: `PaymentAccepted`.
- **Notification:** informs an interested party that something changed, often with limited detail.

Use past-tense names for events where practical. An event should describe a business fact, not an internal method call.

Example event flow:

```text
Payment API
   |
   | InitiatePayment command
   v
Payment Service
   |
   | commits payment + outbox record
   v
Outbox Publisher
   |
   | PaymentAccepted event
   v
Kafka topic: payment.events
   |                  |
   v                  v
Risk Consumer     Notification Consumer
```

The payment service owns the payment state. Consumers own their own processing and projections.

## 3. Event contract design

A useful event envelope may include:

```json
{
  "eventId": "evt-123",
  "eventType": "PaymentAccepted",
  "eventVersion": 1,
  "occurredAt": "2026-11-07T10:15:30Z",
  "producer": "payment-service",
  "correlationId": "corr-456",
  "causationId": "cmd-789",
  "aggregateId": "payment-9001",
  "data": {
    "paymentId": "payment-9001",
    "sourceAccountId": "account-1001",
    "amount": {
      "value": "1250.00",
      "currency": "INR"
    }
  }
}
```

Design considerations:
- Stable event identity for deduplication.
- Event type and schema version.
- Occurrence time and, where needed, sequence/version.
- Correlation and causation identifiers.
- Producer/owner and clear data semantics.
- Minimal sensitive data; avoid publishing credentials or unnecessary personal information.
- Explicit compatibility and evolution policy.

Do not assume every consumer will upgrade at the same time. Prefer additive compatible changes, define how unknown fields and enum values are handled, and test schema compatibility in CI.

## 4. Kafka topic and partition design

A topic is a logical stream. A partition is an ordered log within that topic.

Choose a message key based on the ordering boundary:
- `accountId` when events for one account must be ordered.
- `paymentId` when payment lifecycle events must be ordered per payment.
- A transaction identifier when ordering is scoped to a transaction aggregate.

The same key normally maps to the same partition under a stable partitioning strategy. Ordering is not global across all partitions.

Review:
- Expected producer throughput and payload size.
- Consumer processing throughput.
- Required parallelism.
- Key distribution and hot partitions.
- Retention and replay needs.
- Replication factor, ISR, and broker capacity.
- Partition expansion implications for key-to-partition mapping and ordering assumptions.

More partitions are not automatically better. Validate operational overhead and consumer recovery behavior.

## 5. Delivery semantics

### At-most-once
A message is delivered zero or one time. Loss can occur, but duplicates are avoided by the chosen acknowledgement/commit strategy.

### At-least-once
A message may be delivered more than once. This is common in robust consumer designs. Consumers must be idempotent.

### Exactly-once
Kafka supports transactional/idempotent producer features for specific Kafka-to-Kafka processing paths when correctly configured. This does not automatically make external database writes, HTTP calls, or financial side effects exactly-once.

For an external side effect, use durable idempotency and reconciliation. Describe the complete boundary when claiming an exactly-once guarantee.

## 6. Transactional outbox pattern

Problem:
- A service commits a database change.
- It separately publishes an event to Kafka.
- A crash between the two actions can create a database/event inconsistency.

Outbox approach:
1. In one local database transaction, update business state and insert an outbox row.
2. Commit the transaction.
3. A publisher reads unpublished outbox rows.
4. It publishes to Kafka.
5. It marks or checkpoints publication.
6. If it crashes after publish but before marking, it may publish again; consumers must deduplicate/idempotently process.

The outbox avoids a dual-write gap between the business database update and recording the event to publish. It does not eliminate duplicates or replace consumer idempotency.

## 7. Idempotent consumer and inbox pattern

A consumer should safely handle redelivery:
1. Read the event and its stable `eventId`.
2. Begin a local database transaction.
3. Insert the event ID into an inbox/deduplication table with a unique constraint.
4. If already processed, skip the business effect.
5. Otherwise apply the business update and record completion in the same transaction.
6. Commit, then acknowledge/commit the Kafka offset according to the consumer design.

The deduplication record and business effect must be atomic within the same transactional resource. External calls need their own idempotency or orchestration strategy.

## 8. Retry and dead-letter design

Classify failures:
- Transient: network timeout, temporary dependency outage, throttling.
- Permanent: invalid schema, unsupported event, business rule failure.
- Poison message: repeatedly fails due to data or code defect.

Recommended controls:
- Bounded retry count and retry duration.
- Exponential backoff with jitter.
- Retry topics or a controlled retry mechanism where ordering implications are understood.
- Dead-letter topic with original event metadata, failure reason, and safe diagnostic context.
- Alerting and ownership for DLQ growth.
- Replay tooling with authorization, audit, and duplicate-safety checks.

Do not retry every error forever. Avoid blocking a partition indefinitely on a poison message unless strict ordering requirements explicitly demand that behavior.

## 9. Ordering and long-running workflows

Kafka ordering is per partition. If events for the same business aggregate must be ordered:
- Use a stable aggregate key.
- Keep related events on the same partition.
- Include aggregate version/sequence where useful.
- Detect stale or out-of-order updates.
- Define behavior during retries and replay.

For long-running payment workflows, use an explicit state machine. Example states might include `RECEIVED`, `VALIDATED`, `ACCEPTED`, `SUBMITTED`, `SETTLED`, `REJECTED`, and `CANCELLED`. Define valid transitions and compensating actions. The actual states must match the payment rail and business domain.

## 10. Eventual consistency and API behavior

After a command is accepted, downstream read models may not update immediately.

API design should:
- Distinguish accepted from completed.
- Return a stable operation/resource identifier.
- Expose a status endpoint or notification mechanism.
- Define expected processing windows and timeout semantics.
- Provide reconciliation for unknown or delayed outcomes.
- Avoid telling customers a payment is complete based only on event publication.

## 11. Security and governance

- Authenticate and authorize producers and consumers.
- Use TLS and approved service identity.
- Apply topic-level ACLs and least privilege.
- Encrypt sensitive data and minimize event payloads.
- Define retention and deletion policies.
- Avoid secrets, full card data, or unnecessary personal data in events.
- Govern schemas and compatibility.
- Audit administrative access and replay operations.
- Define ownership, support, and data classification per topic.

## 12. Observability and operations

Monitor:
- Producer send rate, errors, retries, and latency.
- Broker throughput, disk, network, under-replicated partitions, and ISR.
- Consumer lag by group and partition.
- Processing latency and failure rate.
- Retry-topic and DLQ depth/age.
- Outbox backlog and oldest unpublished record.
- Duplicate detection rate.
- End-to-end business processing time.

Propagate event ID, correlation ID, causation ID, and trace context where supported. Alert on business symptoms as well as infrastructure metrics—for example, payment acceptance rising while settlement completion stalls.

## 13. Banking example: payment lifecycle

Illustrative flow:
1. Client submits payment with an idempotency key.
2. Payment service validates and persists the payment plus outbox event atomically.
3. Outbox publisher publishes `PaymentAccepted`.
4. Risk service evaluates the payment and emits a decision.
5. Payment orchestration advances the state.
6. Payment rail adapter submits the instruction.
7. Settlement/reconciliation events update the payment state.
8. Notification service informs the customer.

Every step needs a defined owner, retry policy, idempotency boundary, timeout behavior, and audit trail. Event publication is not proof of settlement.

## 14. Architect-level interview questions

1. When would you choose Kafka over synchronous REST?
2. What is the difference between a command and an event?
3. How do you choose a Kafka message key?
4. Explain at-most-once, at-least-once, and exactly-once semantics.
5. Why does Kafka exactly-once not automatically cover a relational database write?
6. Explain the transactional outbox pattern and its limitations.
7. How do you make consumers idempotent?
8. How do you handle poison messages and DLQs?
9. How do you preserve ordering for account/payment events?
10. What happens when a consumer group is slower than producers?
11. How do you evolve event schemas safely?
12. How would you reconcile an unknown payment outcome?

## Suggested hands-on deliverables

- `payment-event-contracts.md`
- `kafka-topic-and-key-design.md`
- `outbox-inbox-design.md`
- `retry-and-dlq-strategy.md`
- `event-ordering-and-schema-evolution.md`
- `event-driven-review-checklist.md`

## Next module

`08-distributed-transactions-and-saga` — orchestration vs choreography, saga state, compensating actions, timeouts, retries, and payment workflow recovery.
