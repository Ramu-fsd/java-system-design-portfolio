# High-Level Design — Payment Gateway Orchestration

## Business problem
Accept merchant payment requests, route to payment processors, handle asynchronous callbacks and provide safe retries and reconciliation.

## Actors
Merchant, shopper, payment gateway, acquiring processor, risk engine, operations

## Logical components
Merchant API, Payment Orchestrator, Routing Engine, Tokenization Adapter, Risk Adapter, Processor Connectors, Webhook Dispatcher, Reconciliation

## Main business flow
Merchant creates payment with idempotency key; gateway authenticates merchant and evaluates risk; routing selects a processor; connector submits payment; synchronous result or signed webhook updates payment state; reconciliation detects missing or conflicting outcomes.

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
Separate payment intent from attempts; use processor adapters and routing policies; store tokens rather than raw card data; treat timeouts as unknown outcomes requiring inquiry/reconciliation, not automatic blind resubmission.
