# Digital Banking Platform

**Domain:** Retail / corporate banking

## Business context
Provide secure digital channels for customer onboarding, account servicing, balances, transfers, statements and alerts while integrating with core banking and financial crime controls.

## Main architecture components
- **Web / Mobile Channels** — capability / integration / platform boundary.
- **WAF / API Gateway** — capability / integration / platform boundary.
- **Identity & Access** — capability / integration / platform boundary.
- **Customer & Account Services** — capability / integration / platform boundary.
- **Payment Orchestration** — capability / integration / platform boundary.
- **Fraud / AML Screening** — capability / integration / platform boundary.
- **Core Ledger / Core Banking** — capability / integration / platform boundary.
- **Kafka Event Platform** — capability / integration / platform boundary.
- **Domain Data Stores** — authoritative or domain-owned persistence.
- **Audit / Observability** — capability / integration / platform boundary.

## Key architecture focus
Keep the core ledger authoritative for booked balances. The digital channel should not calculate authoritative balances from stale caches. Payment state and ledger posting are distinct; reconcile them.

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
accountId for account-scoped events; paymentId for payment lifecycle

Reference design only. Validate details against the target institution's core systems, processor contracts, jurisdiction and control framework.
