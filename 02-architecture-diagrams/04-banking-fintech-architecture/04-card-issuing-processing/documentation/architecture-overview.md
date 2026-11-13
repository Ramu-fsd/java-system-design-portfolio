# Card Issuing & Processing — Architecture Overview

## Business context
Manage cardholder and card lifecycle, authorization decisions, spending controls, clearing, settlement, disputes and cardholder notifications.

## Logical components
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

## End-to-end flow
1. A customer, merchant, advisor, partner or external financial network initiates a request.
2. The edge layer applies network protections, request validation and identity-token checks.
3. The owning domain service authenticates the caller's permissions and validates business rules.
4. The service persists its own workflow state and an outbox record when publishing an event.
5. Domain services call authoritative systems for decisions or financial posting where required.
6. Events drive independent downstream projections, notifications, audit and reporting.
7. Reconciliation resolves differences between internal state and external systems of record.

## Domain-specific architectural focus
Authorization decisions have strict latency and availability needs. Distinguish authorization holds from clearing and final ledger postings. Protect PAN and sensitive authentication data according to applicable card-data standards.

## Consistency model
Use strong consistency inside the transaction boundary that protects a financial invariant. Use asynchronous events for downstream propagation and projections, with explicit freshness indicators and reconciliation.
