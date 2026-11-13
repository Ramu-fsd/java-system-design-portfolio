# Payment Gateway & Orchestration — Integration, API and Event Contracts

## Synchronous interfaces
Use REST or approved RPC for immediate validation, queries and decisions where a response is required. Define authentication, authorization, idempotency, timeout, rate-limit, error and versioning behavior.

## Asynchronous interfaces
Use domain events for facts that have occurred and commands for requested actions. Use an outbox/CDC pattern for reliable publication and idempotent consumers for at-least-once delivery.

## Example event envelope
```json
{
  "eventId": "uuid",
  "eventType": "BusinessStateChanged",
  "eventVersion": 1,
  "occurredAt": "2026-11-07T10:15:30Z",
  "producer": "domain-service",
  "aggregateType": "BusinessAggregate",
  "aggregateId": "aggregate-123",
  "aggregateVersion": 4,
  "correlationId": "workflow-456",
  "causationId": "command-789",
  "data": {}
}
```

## Contract controls
- Publish schemas through a governed registry with compatibility checks.
- Avoid sensitive payload fields; use opaque references for protected data.
- Define timeouts and retry budgets per dependency.
- Preserve trace context, correlation IDs and business identifiers.
- Document external partner SLAs, certificates, cut-off times, file formats and reconciliation obligations.
