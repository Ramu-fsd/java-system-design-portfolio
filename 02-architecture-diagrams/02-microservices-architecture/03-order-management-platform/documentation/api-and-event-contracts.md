# API and Event Contracts — Order Management Platform

## 1. API design guidelines

- Use resource-oriented, versioned APIs with stable error semantics.
- Propagate request and trace context.
- Define authentication scopes and business authorization rules.
- Specify timeouts, pagination, idempotency and concurrency behavior.
- Use optimistic concurrency (for example, ETag/version) where concurrent updates are possible.
- Do not expose internal database models as public API contracts.

## 2. Illustrative API endpoints

| Capability | Method | Example endpoint | Notes |
|---|---|---|---|
| Create / submit | POST | `/api/v1/commands` | Require idempotency for non-repeatable business commands |
| Read aggregate | GET | `/api/v1/resources/{id}` | Read from owning service or documented projection |
| Change state | POST/PATCH | `/api/v1/resources/{id}/actions` | Validate legal state transition |
| Search | GET | `/api/v1/resources?status=...` | Pagination and filter limits required |

Replace generic paths with domain-specific resource names during implementation.

## 3. Illustrative event catalogue

- `OrderAccepted` — publish only after the owning service has committed the corresponding local state.
- `AllocationSucceeded` — publish only after the owning service has committed the corresponding local state.
- `AllocationFailed` — publish only after the owning service has committed the corresponding local state.
- `PaymentAuthorized` — publish only after the owning service has committed the corresponding local state.
- `PaymentCompensated` — publish only after the owning service has committed the corresponding local state.
- `FulfillmentStarted` — publish only after the owning service has committed the corresponding local state.
- `OrderCompleted` — publish only after the owning service has committed the corresponding local state.
- `OrderCancelled` — publish only after the owning service has committed the corresponding local state.

## 4. Event envelope

```json
{
  "eventId": "uuid",
  "eventType": "DomainEventName",
  "eventVersion": 1,
  "occurredAt": "2026-01-01T10:00:00Z",
  "producer": "owning-service",
  "correlationId": "workflow-reference",
  "traceparent": "W3C trace context",
  "data": {
    "aggregateId": "domain-identifier",
    "aggregateVersion": 12
  }
}
```

Use schema registry or an equivalent governed schema process. Define compatibility policy, required fields, optional field evolution and consumer expectations.

## 5. Delivery and idempotency

- Assume at-least-once delivery unless the end-to-end design proves otherwise.
- Use outbox publication to avoid a database/broker dual-write gap.
- Consumers maintain an inbox/deduplication record or equivalent idempotent state transition.
- Partition keys must reflect ordering requirements and avoid hot-key concentration.
- Retry transient failures with bounded backoff and jitter; route poison messages to an owned DLQ.
- Document replay authorization and side-effect safety.
