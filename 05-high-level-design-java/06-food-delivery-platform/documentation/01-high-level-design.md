# High-Level Design — Food Delivery Platform

## Business problem
Coordinate customer ordering, restaurant acceptance, courier assignment, delivery tracking and payment across multiple parties.

## Actors
Customer, restaurant, courier, operations dispatcher, payment provider

## Logical components
Customer BFF, Restaurant Service, Menu/Catalog, Order Service, Dispatch, Courier Location, Payment, Delivery Tracking, Notification

## Main business flow
Customer submits order; restaurant accepts or rejects; payment authorization and preparation proceed; dispatch assigns courier; delivery events update customer; capture/refund follows completion or cancellation policy.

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
Use an order saga with explicit restaurant and courier milestones; authorize before capture; track courier location separately from order state; make notifications idempotent.
