# High-Level Design — E-commerce Platform

## Business problem
Support product discovery, cart, checkout, inventory reservation, payment and order fulfilment at seasonal traffic peaks.

## Actors
Customer, catalog manager, warehouse, payment provider, fulfilment partner

## Logical components
Web/BFF, Catalog, Search, Cart, Pricing, Inventory, Order, Payment Adapter, Fulfilment, Notification

## Main business flow
Customer browses cached catalog/search; checkout creates pending order; inventory is reserved; payment is authorized; order is confirmed through a saga; failures trigger compensation such as reservation release or void.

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
Use read-optimized catalog/search; authoritative inventory reservations; saga orchestration for checkout; cache-aside for catalog with explicit invalidation and bounded staleness.
