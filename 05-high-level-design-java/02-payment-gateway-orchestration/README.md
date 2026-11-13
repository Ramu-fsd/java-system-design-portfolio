# Payment Gateway Orchestration

## Business problem
Accept merchant payment requests, route to payment processors, handle asynchronous callbacks and provide safe retries and reconciliation.

## Actors
Merchant, shopper, payment gateway, acquiring processor, risk engine, operations

## Core components
Merchant API, Payment Orchestrator, Routing Engine, Tokenization Adapter, Risk Adapter, Processor Connectors, Webhook Dispatcher, Reconciliation

## Included design artifacts
- High-level design and low-level design
- API contracts and data design
- NFR, capacity and scalability
- Security and compliance
- Deployment and operations
- Architecture Decision Records
- Editable Draw.io diagrams and Mermaid source

## Technology alignment
Java 21, Spring Boot, Kafka/Confluent, relational persistence, Redis where justified, AWS and ROSA/OpenShift on AWS.
