# High-Level Design — Order Management System

## Business problem
Coordinate order lifecycle across channels, inventory, payment, warehouse and customer notifications with traceable state transitions.

## Actors
Customer, sales channel, order operator, warehouse, payment service

## Logical components
Order API, Order Domain Service, Workflow Coordinator, Inventory Adapter, Payment Adapter, Fulfilment Adapter, Event Publisher, Query Projection

## Main business flow
Order command is validated and persisted; workflow issues reserve and payment commands; each response advances state; domain events update read projections; compensation or manual review handles terminal failures.

## Architecture boundaries
- Synchronous path: authentication, validation, authorization and durable command acceptance.
- Asynchronous path: events, projections, notifications and long-running work.
- External integrations: provider adapters, explicit timeouts and contract validation.
- Data ownership: each service owns its authoritative write model.

## Technology mapping
- Java 21 and Spring Boot for domain and application services.
- Kafka/Confluent for asynchronous events where decoupling is valuable.
- PostgreSQL or Oracle for transactional relational data; other stores only for demonstrated access patterns.
- Redis for cache or ephemeral coordination, never as the sole financial source of truth.
- ROSA/OpenShift on AWS for container workloads.
- Jenkins/Bitbucket and Terraform for controlled delivery and infrastructure.

## Key design decisions
Model order lifecycle as explicit state machine; use optimistic concurrency/version checks; separate write model from query projection only where query scale warrants it.
