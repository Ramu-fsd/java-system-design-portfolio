# High-Level Design — Banking Fund Transfer System

## Business problem
Securely transfer funds between customer accounts with strong ledger correctness, idempotency, auditability and operational controls.

## Actors
Retail customer, corporate channel, operations analyst, fraud/risk service

## Logical components
API Gateway, Identity Adapter, Transfer Service, Account Service, Ledger Service, Limits & Fraud Service, Notification Service, Reconciliation Worker

## Main business flow
Client submits an idempotent transfer command; Transfer Service validates ownership and limits; a transactional ledger operation records debit/credit postings; an outbox publishes TransferPosted; notifications and downstream views update asynchronously.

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
Use a double-entry ledger as the financial source of truth; enforce idempotency at the command boundary; use transactional outbox for event publication; never treat cache or Kafka as the authoritative balance.
