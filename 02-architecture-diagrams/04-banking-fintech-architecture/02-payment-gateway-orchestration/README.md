# Payment Gateway & Orchestration

**Domain:** Merchant acquiring / payment services

## Business context
Accept merchant payment requests, authenticate merchants, apply risk controls, route to acquirers or processors, manage authorization/capture/refund and reconcile settlement.

## Main architecture components
- **Merchant Systems** — capability / integration / platform boundary.
- **API Gateway / WAF** — capability / integration / platform boundary.
- **Gateway API** — capability / integration / platform boundary.
- **Payment Router** — capability / integration / platform boundary.
- **Risk & Fraud** — capability / integration / platform boundary.
- **Acquirer / Processor** — capability / integration / platform boundary.
- **Internal Ledger** — capability / integration / platform boundary.
- **Kafka Events** — capability / integration / platform boundary.
- **Payment State + Outbox** — authoritative or domain-owned persistence.
- **Settlement Reconciliation** — capability / integration / platform boundary.

## Key architecture focus
Model authorization, capture, void, refund, settlement and chargeback as separate states. An upstream timeout can leave the processor outcome unknown; use processor inquiry and reconciliation before resubmitting.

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
merchantId + idempotencyKey for request deduplication; paymentId for lifecycle ordering

Reference design only. Validate details against the target institution's core systems, processor contracts, jurisdiction and control framework.
