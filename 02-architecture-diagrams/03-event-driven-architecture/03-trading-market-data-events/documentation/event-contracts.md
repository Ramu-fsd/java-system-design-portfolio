# Trading and Market Data Events — Event Contracts

## Event envelope
```json
{
  "eventId": "uuid",
  "eventType": "MarketDataReceived",
  "eventVersion": 1,
  "occurredAt": "2026-11-07T10:15:30Z",
  "producer": "owning-service",
  "aggregateType": "Aggregate",
  "aggregateId": "business-key",
  "aggregateVersion": 1,
  "correlationId": "workflow-id",
  "causationId": "command-or-event-id",
  "data": {}
}
```

## Candidate domain events
- `MarketDataReceived`
- `MarketDataNormalized`
- `QuoteUpdated`
- `TradeReported`
- `FeedGapDetected`
- `InstrumentHalted`

## Partitioning
Recommended starting key: `instrumentId (or instrumentId + venue)`. Confirm that events for the same business aggregate need ordered processing. Monitor skew and hot partitions; increasing partition count can alter key-to-partition mapping.

## Contract governance
- Define schema format and compatibility mode in Schema Registry.
- Use additive optional fields and explicit event versions.
- Maintain producer/consumer ownership and a topic catalogue.
- Contract-test producers and consumers in CI.
- Never put credentials, secrets, or unnecessary sensitive data in event payloads.
