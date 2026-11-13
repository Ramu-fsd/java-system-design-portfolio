# Banking Payment Events

**Domain:** Banking / payments

## Business problem
Coordinate payment acceptance, risk screening, account validation, ledger posting, notifications, and reconciliation without coupling every participant synchronously.

## Architecture at a glance
See `diagrams/high-level-architecture.drawio`, `diagrams/event-flow.drawio`, and `mermaid/high-level-architecture.mmd`.

## Main capabilities
- **Payment API** — domain capability or platform component.
- **Payment Service** — domain capability or platform component.
- **Risk Screening** — domain capability or platform component.
- **Ledger Service** — domain capability or platform component.
- **Kafka Event Platform** — domain capability or platform component.
- **Notification Service** — domain capability or platform component.
- **Reconciliation** — domain capability or platform component.
- **Payment DB / Outbox** — domain capability or platform component.
- **Ledger DB** — domain capability or platform component.

## Key event catalogue
- `PaymentAccepted`
- `RiskApproved`
- `RiskRejected`
- `LedgerPostingRequested`
- `LedgerPosted`
- `PaymentCompleted`
- `PaymentFailed`

## Partition key
`paymentId` — validate key cardinality, hot-key risk, and required ordering scope before production.

## Architect's focus
Financial correctness is anchored by the ledger. Payment orchestration must not write ledger tables. A ledger posting must be atomic and immutable; corrections use compensating entries. A timeout after posting is ambiguous, so query by durable payment/idempotency key before retrying.

## Further reading
- `documentation/architecture-overview.md`
- `documentation/event-contracts.md`
- `documentation/reliability-and-failure-handling.md`
- `documentation/security-nfr-and-operations.md`
- `documentation/architecture-decisions.md`

This is an illustrative reference architecture, not a production deployment blueprint.
