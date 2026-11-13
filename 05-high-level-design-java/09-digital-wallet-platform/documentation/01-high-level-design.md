# High-Level Design — Digital Wallet Platform

## Business problem
Maintain wallet balances and execute top-ups, peer transfers, merchant payments and withdrawals safely.

## Actors
Wallet user, merchant, bank/payment rail, fraud service, operations

## Logical components
Wallet API, Customer/Identity, Wallet Ledger, Limits & Risk, Funding Adapter, Merchant Payments, Notification, Reconciliation

## Main business flow
Wallet command is authenticated and idempotent; risk and limits are checked; ledger posts balanced entries; external funding/withdrawal uses pending state and reconciliation; events update statements and notifications.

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
Ledger is source of truth; balance is a derived projection or transactionally maintained account total; use step-up authentication and risk checks for sensitive operations.
