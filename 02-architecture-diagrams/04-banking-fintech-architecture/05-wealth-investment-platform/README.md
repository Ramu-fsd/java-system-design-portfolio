# Wealth & Investment Platform

**Domain:** Wealth management / investments

## Business context
Support investor onboarding, suitability, portfolio views, investment orders, market data, execution, custody integration, valuation and client reporting.

## Main architecture components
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

## Key architecture focus
Keep order intent, execution, settlement and portfolio positions distinct. Market data is time-sensitive and must carry source and timestamp metadata. Custodian statements and internal projections need reconciliation.

## Diagrams
- `diagrams/high-level-architecture.drawio`
- `diagrams/component-and-integration-view.drawio`
- `mermaid/high-level-architecture.mmd`
- `mermaid/critical-business-flow.mmd`

## Documentation
- `architecture-overview.md`
- `domain-boundaries-and-data-ownership.md`
- `integration-and-api-event-contracts.md`
- `security-nfr-and-operations.md`
- `architecture-decisions.md`

## Starting partition / correlation key
portfolioId for portfolio changes; orderId for order lifecycle; instrumentId for market data

Reference design only. Validate details against the target institution's core systems, processor contracts, jurisdiction and control framework.
