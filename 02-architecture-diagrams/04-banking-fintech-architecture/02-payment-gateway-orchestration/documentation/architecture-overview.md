# Payment Gateway & Orchestration — Architecture Overview

## Business context
Accept merchant payment requests, authenticate merchants, apply risk controls, route to acquirers or processors, manage authorization/capture/refund and reconcile settlement.

## Logical components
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

## End-to-end flow
1. A customer, merchant, advisor, partner or external financial network initiates a request.
2. The edge layer applies network protections, request validation and identity-token checks.
3. The owning domain service authenticates the caller's permissions and validates business rules.
4. The service persists its own workflow state and an outbox record when publishing an event.
5. Domain services call authoritative systems for decisions or financial posting where required.
6. Events drive independent downstream projections, notifications, audit and reporting.
7. Reconciliation resolves differences between internal state and external systems of record.

## Domain-specific architectural focus
Model authorization, capture, void, refund, settlement and chargeback as separate states. An upstream timeout can leave the processor outcome unknown; use processor inquiry and reconciliation before resubmitting.

## Consistency model
Use strong consistency inside the transaction boundary that protects a financial invariant. Use asynchronous events for downstream propagation and projections, with explicit freshness indicators and reconciliation.
