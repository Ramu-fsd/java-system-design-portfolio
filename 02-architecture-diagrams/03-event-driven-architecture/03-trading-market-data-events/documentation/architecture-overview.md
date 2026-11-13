# Trading and Market Data Events — Architecture Overview

## Context
Ingest market data, normalize it, distribute it to pricing/risk/analytics consumers, and support replay while controlling latency and data quality.

## Components
- **Exchange / Vendor Feeds** — domain capability or platform component.
- **Feed Ingestion** — domain capability or platform component.
- **Normalization** — domain capability or platform component.
- **Kafka Topics** — domain capability or platform component.
- **Pricing Consumers** — domain capability or platform component.
- **Risk Consumers** — domain capability or platform component.
- **Analytics / Lake** — domain capability or platform component.
- **Schema Registry** — domain capability or platform component.
- **Immutable Archive** — domain capability or platform component.

## Event flow
1. A user, upstream system, or device initiates a business command.
2. The owning service validates the command and commits its local state.
3. The service records an outbox event in the same local transaction where applicable.
4. A relay/CDC process publishes the event to the broker.
5. Independent consumer groups react and update only their own data stores.
6. The platform tracks business completion, failures, and reconciliation independently of transport acknowledgement.

## Domain-specific considerations
Partitioning by instrument supports per-instrument order but can create hot keys. Define timestamp semantics, sequence numbers, late/out-of-order handling, feed-gap detection, and replay boundaries. Do not claim Kafka is a hard real-time exchange matching engine.

## Ownership boundaries
Each service owns its schema and write model. Consumers may maintain read models or projections, but must not write into another service's database. Cross-service workflows use events, commands, and explicit process state.
