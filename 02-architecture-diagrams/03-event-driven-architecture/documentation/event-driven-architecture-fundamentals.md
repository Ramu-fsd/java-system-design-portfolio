# Event-Driven Architecture Fundamentals

## 1. Core building blocks
- **Producer:** publishes an event after a business fact occurs.
- **Broker:** durably stores and distributes events.
- **Consumer:** reacts to an event and performs a local action.
- **Topic:** named stream of related events.
- **Partition:** ordered log segment; ordering is scoped to a partition.
- **Consumer group:** scales consumers while assigning each partition to one group member at a time.
- **Schema registry:** stores and validates event schemas and compatibility rules.

## 2. Event vs command vs query
| Message | Intent | Example |
|---|---|---|
| Command | Ask a component to do something | `ReserveInventory` |
| Event | State that something happened | `InventoryReserved` |
| Query | Request current information | `GetOrderStatus` |

Avoid naming an event as a future intention. `PaymentCaptured` is a fact; `CapturePayment` is a command.

## 3. Delivery semantics
- At-most-once: a message may be lost, but is not redelivered.
- At-least-once: a message is retried; duplicates are possible.
- Exactly-once processing: narrowly scoped broker/stream guarantees may exist, but do not automatically cover external databases, payment gateways, or arbitrary side effects.
- Practical business design: at-least-once transport + idempotent processing + durable state transitions.

## 4. Reliable publication
A database update and Kafka publish are two separate writes. A crash between them can produce a lost event or an event for an uncommitted change.

**Transactional outbox:**
1. Update business tables and insert an outbox row in one local DB transaction.
2. A relay or CDC connector publishes the outbox record.
3. Mark/track publication safely.
4. Consumers deduplicate by event ID and apply state changes transactionally.

## 5. Consumer reliability
- Commit offsets only after the corresponding durable business action succeeds.
- Use event ID / aggregate ID / version for deduplication and ordering checks.
- Retry transient failures with bounded exponential backoff and jitter.
- Send poison messages to a DLQ after controlled attempts; alert and provide replay tooling.
- Do not silently discard malformed or financially significant events.

## 6. Partitioning and ordering
Choose a key that matches the aggregate whose ordering matters (e.g. `paymentId`, `orderId`, `claimId`). A hot key can overload one partition. Increasing partition count can change key-to-partition mapping and affect ordering assumptions. Use explicit sequence/version checks where required.

## 7. Schema evolution
- Prefer additive optional fields with safe defaults.
- Avoid changing the meaning or type of an existing field.
- Define compatibility mode and producer/consumer rollout order.
- Include `eventId`, `eventType`, `eventVersion`, `occurredAt`, `producer`, `correlationId`, `aggregateId`, and trace context as appropriate.
- Do not put secrets, full payment card data, or unnecessary personal data in events.

## 8. Observability
Track publish rate, consumer lag, processing latency, retry rate, DLQ depth, rebalance frequency, broker health, and end-to-end business completion time. Propagate trace and correlation identifiers across asynchronous boundaries.
