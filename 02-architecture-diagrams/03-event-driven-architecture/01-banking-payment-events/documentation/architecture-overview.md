# Banking Payment Events — Architecture Overview

## Context
Coordinate payment acceptance, risk screening, account validation, ledger posting, notifications, and reconciliation without coupling every participant synchronously.

## Components
- **Payment API** — domain capability or platform component.
- **Payment Service** — domain capability or platform component.
- **Risk Screening** — domain capability or platform component.
- **Ledger Service** — domain capability or platform component.
- **Kafka Event Platform** — domain capability or platform component.
- **Notification Service** — domain capability or platform component.
- **Reconciliation** — domain capability or platform component.
- **Payment DB / Outbox** — domain capability or platform component.
- **Ledger DB** — domain capability or platform component.

## Event flow
1. A user, upstream system, or device initiates a business command.
2. The owning service validates the command and commits its local state.
3. The service records an outbox event in the same local transaction where applicable.
4. A relay/CDC process publishes the event to the broker.
5. Independent consumer groups react and update only their own data stores.
6. The platform tracks business completion, failures, and reconciliation independently of transport acknowledgement.

## Domain-specific considerations
Financial correctness is anchored by the ledger. Payment orchestration must not write ledger tables. A ledger posting must be atomic and immutable; corrections use compensating entries. A timeout after posting is ambiguous, so query by durable payment/idempotency key before retrying.

## Ownership boundaries
Each service owns its schema and write model. Consumers may maintain read models or projections, but must not write into another service's database. Cross-service workflows use events, commands, and explicit process state.
