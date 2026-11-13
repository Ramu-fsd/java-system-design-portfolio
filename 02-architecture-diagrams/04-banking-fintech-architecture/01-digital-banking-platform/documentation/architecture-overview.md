# Digital Banking Platform — Architecture Overview

## Business context
Provide secure digital channels for customer onboarding, account servicing, balances, transfers, statements and alerts while integrating with core banking and financial crime controls.

## Logical components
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

## End-to-end flow
1. A customer, merchant, advisor, partner or external financial network initiates a request.
2. The edge layer applies network protections, request validation and identity-token checks.
3. The owning domain service authenticates the caller's permissions and validates business rules.
4. The service persists its own workflow state and an outbox record when publishing an event.
5. Domain services call authoritative systems for decisions or financial posting where required.
6. Events drive independent downstream projections, notifications, audit and reporting.
7. Reconciliation resolves differences between internal state and external systems of record.

## Domain-specific architectural focus
Keep the core ledger authoritative for booked balances. The digital channel should not calculate authoritative balances from stale caches. Payment state and ledger posting are distinct; reconcile them.

## Consistency model
Use strong consistency inside the transaction boundary that protects a financial invariant. Use asynchronous events for downstream propagation and projections, with explicit freshness indicators and reconciliation.
