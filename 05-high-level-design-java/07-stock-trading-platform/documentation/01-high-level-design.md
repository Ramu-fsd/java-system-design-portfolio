# High-Level Design — Stock Trading Platform

## Business problem
Accept, validate, route and track orders while maintaining strict controls around order state, market connectivity and audit.

## Actors
Investor, broker/dealer, risk engine, exchange/broker venue, compliance operator

## Logical components
Trading API, Identity & Entitlements, Pre-trade Risk, Order Management, Venue Gateway, Market Data Adapter, Execution Processor, Position Service, Audit

## Main business flow
Order is authenticated and checked against limits; OMS records accepted order; venue gateway submits; execution reports update order and positions; reconciliation compares internal state with venue statements.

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
Use durable order state and sequence/version checks; isolate market data from order command path; apply pre-trade controls synchronously; reconcile venue state continuously.
