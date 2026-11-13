# High-Level Design — Notification Platform

## Business problem
Deliver transactional and operational notifications across email, SMS, push and webhook channels with preferences, retries and delivery visibility.

## Actors
Product services, customer, channel provider, operations

## Logical components
Notification API, Template Service, Preference Service, Routing/Policy, Kafka, Channel Workers, Provider Adapters, Delivery Status, DLQ Replay

## Main business flow
Producer submits notification intent or outbox event; platform validates preferences and template; channel worker sends via provider; delivery callbacks update status; retry policy and DLQ support controlled recovery.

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
Decouple acceptance from delivery using Kafka; use per-channel bounded workers and provider adapters; apply tenant quotas, preference checks and PII-safe templates.
