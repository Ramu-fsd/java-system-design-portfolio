# Card Issuing & Processing

**Domain:** Cards / issuer processing

## Business context
Manage cardholder and card lifecycle, authorization decisions, spending controls, clearing, settlement, disputes and cardholder notifications.

## Main architecture components
- **Cardholder / Merchant Channels** — capability / integration / platform boundary.
- **Issuer API / Switch** — capability / integration / platform boundary.
- **Card Lifecycle Service** — capability / integration / platform boundary.
- **Authorization & Limits** — capability / integration / platform boundary.
- **Card Network / Processor** — capability / integration / platform boundary.
- **Issuer Ledger** — capability / integration / platform boundary.
- **Kafka Card Events** — capability / integration / platform boundary.
- **Fraud Engine** — capability / integration / platform boundary.
- **Card / Limit Store** — authoritative or domain-owned persistence.
- **Clearing / Disputes / Ops** — capability / integration / platform boundary.

## Key architecture focus
Authorization decisions have strict latency and availability needs. Distinguish authorization holds from clearing and final ledger postings. Protect PAN and sensitive authentication data according to applicable card-data standards.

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
cardToken or cardAccountId for card lifecycle; transactionId for authorization/clearing correlation

Reference design only. Validate details against the target institution's core systems, processor contracts, jurisdiction and control framework.
