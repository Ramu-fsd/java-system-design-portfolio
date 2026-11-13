# E-commerce Order Lifecycle Events — Architecture Overview

## Context
Coordinate checkout, inventory, payment, fulfilment, shipment, and customer communication using asynchronous workflows.

## Components
- **Web / Mobile** — domain capability or platform component.
- **Order Service** — domain capability or platform component.
- **Inventory Service** — domain capability or platform component.
- **Payment Service** — domain capability or platform component.
- **Kafka Event Platform** — domain capability or platform component.
- **Fulfilment / Shipping** — domain capability or platform component.
- **Notification Service** — domain capability or platform component.
- **Order DB + Outbox** — domain capability or platform component.
- **Inventory DB** — domain capability or platform component.

## Event flow
1. A user, upstream system, or device initiates a business command.
2. The owning service validates the command and commits its local state.
3. The service records an outbox event in the same local transaction where applicable.
4. A relay/CDC process publishes the event to the broker.
5. Independent consumer groups react and update only their own data stores.
6. The platform tracks business completion, failures, and reconciliation independently of transport acknowledgement.

## Domain-specific considerations
Use a saga/process manager for multi-step checkout. Compensation is business-specific: release reserved stock, void/refund payment, and transition order state. Do not assume all steps can be rolled back like a single database transaction.

## Ownership boundaries
Each service owns its schema and write model. Consumers may maintain read models or projections, but must not write into another service's database. Cross-service workflows use events, commands, and explicit process state.
