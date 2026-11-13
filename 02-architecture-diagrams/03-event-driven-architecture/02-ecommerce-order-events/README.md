# E-commerce Order Lifecycle Events

**Domain:** Retail / commerce

## Business problem
Coordinate checkout, inventory, payment, fulfilment, shipment, and customer communication using asynchronous workflows.

## Architecture at a glance
See `diagrams/high-level-architecture.drawio`, `diagrams/event-flow.drawio`, and `mermaid/high-level-architecture.mmd`.

## Main capabilities
- **Web / Mobile** — domain capability or platform component.
- **Order Service** — domain capability or platform component.
- **Inventory Service** — domain capability or platform component.
- **Payment Service** — domain capability or platform component.
- **Kafka Event Platform** — domain capability or platform component.
- **Fulfilment / Shipping** — domain capability or platform component.
- **Notification Service** — domain capability or platform component.
- **Order DB + Outbox** — domain capability or platform component.
- **Inventory DB** — domain capability or platform component.

## Key event catalogue
- `OrderPlaced`
- `StockReserved`
- `StockReservationRejected`
- `PaymentAuthorized`
- `PaymentDeclined`
- `ShipmentCreated`
- `OrderCompleted`
- `OrderCancelled`

## Partition key
`orderId` — validate key cardinality, hot-key risk, and required ordering scope before production.

## Architect's focus
Use a saga/process manager for multi-step checkout. Compensation is business-specific: release reserved stock, void/refund payment, and transition order state. Do not assume all steps can be rolled back like a single database transaction.

## Further reading
- `documentation/architecture-overview.md`
- `documentation/event-contracts.md`
- `documentation/reliability-and-failure-handling.md`
- `documentation/security-nfr-and-operations.md`
- `documentation/architecture-decisions.md`

This is an illustrative reference architecture, not a production deployment blueprint.
