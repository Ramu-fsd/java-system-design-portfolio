# Event Contract and Governance Guide

## Recommended envelope
```json
{
  "eventId": "uuid",
  "eventType": "PaymentCaptured",
  "eventVersion": 1,
  "occurredAt": "2026-11-07T10:15:30Z",
  "producer": "payment-service",
  "aggregateType": "Payment",
  "aggregateId": "payment-123",
  "aggregateVersion": 7,
  "correlationId": "transfer-456",
  "causationId": "command-789",
  "data": {}
}
```

## Contract rules
1. Use stable, domain-owned event names and topic ownership.
2. Publish only fields required by authorized consumers.
3. Define compatibility policy in Schema Registry.
4. Maintain examples, owners, retention, classification, and consumer inventory.
5. Test producer and consumer contracts in CI.
6. Deprecate fields through an announced migration period; do not remove them abruptly.
7. Keep event payloads self-describing enough for replay and audit, but avoid duplicating sensitive data.

## Topic naming example
`<domain>.<aggregate>.<event>.v<major>` — for example `payments.transfer.completed.v1`.

Naming conventions vary by organization; consistency and ownership matter more than one universal format.

## Operational metadata
Document partition key, partition count rationale, replication factor, retention, cleanup policy, min ISR, ACLs, schema compatibility, PII classification, expected throughput, and replay procedure for every production topic.
