# Wealth & Investment Platform — Architecture Overview

## Business context
Support investor onboarding, suitability, portfolio views, investment orders, market data, execution, custody integration, valuation and client reporting.

## Logical components
- **Investor Portal / Advisor UI** — capability / integration / platform boundary.
- **Investment API** — capability / integration / platform boundary.
- **Identity / Suitability** — capability / integration / platform boundary.
- **Portfolio Service** — capability / integration / platform boundary.
- **Order Management** — capability / integration / platform boundary.
- **Market Data Provider** — capability / integration / platform boundary.
- **Broker / Exchange** — capability / integration / platform boundary.
- **Custodian / Fund Admin** — capability / integration / platform boundary.
- **Kafka Investment Events** — capability / integration / platform boundary.
- **Portfolio & Order Stores** — authoritative or domain-owned persistence.

## End-to-end flow
1. A customer, merchant, advisor, partner or external financial network initiates a request.
2. The edge layer applies network protections, request validation and identity-token checks.
3. The owning domain service authenticates the caller's permissions and validates business rules.
4. The service persists its own workflow state and an outbox record when publishing an event.
5. Domain services call authoritative systems for decisions or financial posting where required.
6. Events drive independent downstream projections, notifications, audit and reporting.
7. Reconciliation resolves differences between internal state and external systems of record.

## Domain-specific architectural focus
Keep order intent, execution, settlement and portfolio positions distinct. Market data is time-sensitive and must carry source and timestamp metadata. Custodian statements and internal projections need reconciliation.

## Consistency model
Use strong consistency inside the transaction boundary that protects a financial invariant. Use asynchronous events for downstream propagation and projections, with explicit freshness indicators and reconciliation.
