# Trading and Market Data Events

**Domain:** Capital markets

## Business problem
Ingest market data, normalize it, distribute it to pricing/risk/analytics consumers, and support replay while controlling latency and data quality.

## Architecture at a glance
See `diagrams/high-level-architecture.drawio`, `diagrams/event-flow.drawio`, and `mermaid/high-level-architecture.mmd`.

## Main capabilities
- **Exchange / Vendor Feeds** — domain capability or platform component.
- **Feed Ingestion** — domain capability or platform component.
- **Normalization** — domain capability or platform component.
- **Kafka Topics** — domain capability or platform component.
- **Pricing Consumers** — domain capability or platform component.
- **Risk Consumers** — domain capability or platform component.
- **Analytics / Lake** — domain capability or platform component.
- **Schema Registry** — domain capability or platform component.
- **Immutable Archive** — domain capability or platform component.

## Key event catalogue
- `MarketDataReceived`
- `MarketDataNormalized`
- `QuoteUpdated`
- `TradeReported`
- `FeedGapDetected`
- `InstrumentHalted`

## Partition key
`instrumentId (or instrumentId + venue)` — validate key cardinality, hot-key risk, and required ordering scope before production.

## Architect's focus
Partitioning by instrument supports per-instrument order but can create hot keys. Define timestamp semantics, sequence numbers, late/out-of-order handling, feed-gap detection, and replay boundaries. Do not claim Kafka is a hard real-time exchange matching engine.

## Further reading
- `documentation/architecture-overview.md`
- `documentation/event-contracts.md`
- `documentation/reliability-and-failure-handling.md`
- `documentation/security-nfr-and-operations.md`
- `documentation/architecture-decisions.md`

This is an illustrative reference architecture, not a production deployment blueprint.
