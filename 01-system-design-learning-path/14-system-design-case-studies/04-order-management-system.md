# Case Study 04 — Order Management System

## 1. Problem statement

Design an order platform that accepts orders, validates products and pricing, reserves inventory, coordinates payment, confirms or cancels orders, and communicates status to customers.

The pattern applies to retail/e-commerce and can be adapted to financial product or service workflows.

## 2. Functional requirements

- Create and query orders.
- Validate price, product, customer, and delivery details.
- Reserve inventory for a limited period.
- Authorize/capture payment according to business policy.
- Confirm, cancel, or expire orders.
- Handle partial fulfillment and returns if in scope.
- Notify customers of status changes.
- Maintain an audit trail and order history.

## 3. HLD

```mermaid
flowchart LR
    CLIENT[Web / Mobile] --> EDGE[API Gateway]
    EDGE --> ORDER[Order Service]
    ORDER --> ODB[(Order DB)]
    ORDER --> OUTBOX[Outbox]
    OUTBOX --> K[Kafka]
    K --> INV[Inventory Service]
    INV --> IDB[(Inventory DB)]
    K --> PAY[Payment Service]
    PAY --> PDB[(Payment DB)]
    PAY --> PSP[Payment Provider]
    K --> SHIP[Fulfillment / Shipping]
    K --> NOTIFY[Notification Service]
```

## 4. Order lifecycle

Example:

`CREATED → PENDING_INVENTORY → PENDING_PAYMENT → CONFIRMED → FULFILLING → SHIPPED → COMPLETED`

Alternative states: `REJECTED`, `CANCELLED`, `EXPIRED`, `PAYMENT_FAILED`, `RETURN_REQUESTED`.

Use an explicit state machine and validate allowed transitions. Do not let unrelated services update arbitrary order status fields.

## 5. Saga example

A distributed order workflow can use an orchestrated Saga:

1. Create order in `PENDING`.
2. Reserve inventory.
3. Authorize payment.
4. Confirm order.
5. Begin fulfillment.

Compensations may include:
- Release inventory reservation.
- Void payment authorization.
- Mark order cancelled and notify customer.

A compensation is a new business action, not a time-travel rollback. If payment has been captured, a refund may be required rather than a void.

## 6. Data and API sketch

- `POST /v1/orders` with an idempotency key.
- `GET /v1/orders/{orderId}`
- `POST /v1/orders/{orderId}/cancellations`

Entities:
- `Order(order_id, customer_ref, status, total, currency, version)`
- `OrderLine(order_id, product_ref, quantity, unit_price)`
- `InventoryReservation(reservation_id, order_id, status, expires_at)`
- `PaymentReference(payment_ref, order_id, status, amount)`

Snapshot price and product description at order time where required for audit and customer contract.

## 7. Reliability and consistency

- Use an outbox to reliably publish order events.
- Make each Saga step idempotent.
- Use reservation expiry and reconciliation for abandoned workflows.
- Define event ordering and version handling.
- Handle duplicate and late events.
- Use optimistic locking or explicit concurrency control for order state transitions.
- Keep inventory availability separate from inventory reservation.

## 8. Failure scenarios

| Failure | Handling |
|---|---|
| Inventory reservation succeeds, payment fails | Release reservation |
| Payment authorization succeeds, order service times out | Query payment by business reference before retry |
| Duplicate order request | Idempotency returns original order |
| Reservation expiry event arrives late | Validate current reservation/order state |
| Shipping event is duplicated | Idempotent fulfillment transition |
| Saga coordinator unavailable | Persist workflow state and resume safely |

## 9. Interview prompts

1. Design an order workflow with inventory and payment services.
2. When would you use Saga orchestration instead of choreography?
3. How do you handle late events and reservation expiry?
4. What is the difference between payment authorization and capture?
5. How do you make order creation idempotent?
