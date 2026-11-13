# Microservices Architecture Comparison Guide

## 1. Compare the five case studies

| Dimension | Banking | E-commerce | Order Management | Insurance | Travel Booking |
|---|---|---|---|---|---|
| Core aggregate | Transfer / ledger posting | Order / inventory reservation | Order state | Policy / claim | Booking / reservation |
| Critical consistency | Financial posting and balance invariants | Inventory and payment coordination | State transitions and fulfillment | Policy/claim state and documents | Availability hold and booking confirmation |
| Typical async events | TransferPosted, TransferRejected | OrderPlaced, InventoryReserved | OrderStatusChanged | ClaimSubmitted, PolicyIssued | ReservationHeld, BookingConfirmed |
| Long-running workflow | Payment settlement / reconciliation | Fulfillment and returns | Multi-step order orchestration | Underwriting and claims | Supplier confirmation and ticketing |
| Key failure risk | Duplicate debit/credit | Oversell or duplicate charge | Stuck order state | Duplicate claim or inconsistent policy | Expired hold or supplier timeout |
| Main design emphasis | Ledger correctness | Inventory/payment Saga | Workflow orchestration | Case management and partner integration | Time-bound reservations and compensation |

## 2. When to use synchronous APIs

Use synchronous calls when:
- The caller needs an immediate decision or response.
- The dependency is bounded and has a clear timeout budget.
- The interaction is query-like or a short command acceptance.

Avoid long synchronous chains. Every additional network hop adds latency, availability dependency and failure propagation.

## 3. When to use events

Use events when:
- Multiple consumers need to react independently.
- The workflow can continue asynchronously.
- The producer should not know every downstream consumer.
- Audit, replay or downstream projections are valuable.

Events require schema governance, idempotent consumers, ordering decisions, retry/DLQ ownership and observability.

## 4. Orchestration vs choreography

**Orchestration** uses a workflow coordinator to track steps, timeouts and compensations. It is useful for long-running workflows with explicit business state and operational visibility.

**Choreography** lets services react to events without a central coordinator. It can reduce central coupling but may make end-to-end workflow state and debugging harder.

Choose based on workflow complexity, business visibility, compensation needs and team ownership—not fashion.

## 5. Distributed transaction strategy

Do not assume a distributed ACID transaction across independent service databases. Common approaches:
- Saga with compensating actions.
- Transactional outbox and idempotent consumers.
- Reservation/hold with expiry.
- Reconciliation and manual exception queues for ambiguous outcomes.

Compensation is a new business action, not a time machine. For example, a refund compensates a charge; it does not erase the original charge.

## 6. Service decomposition checklist

For each proposed service, document:
- Business capability and bounded context.
- Owned data and aggregate invariants.
- Commands, queries and published events.
- Upstream/downstream dependencies.
- Availability and latency needs.
- Security classification and authorization rules.
- Team ownership and deployment lifecycle.
- Failure modes and operational runbooks.

Avoid splitting a cohesive domain into many tiny services without independent scaling, deployment, ownership or isolation benefits.
