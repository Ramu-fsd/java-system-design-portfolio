# High-Level Design — Insurance Claims Platform

## Business problem
Receive claims, validate policy coverage, assess evidence, coordinate adjusters and settle approved claims with auditability.

## Actors
Policyholder, broker, claims adjuster, fraud investigator, finance/settlement team

## Logical components
Claims API, Policy Adapter, Document Service, Workflow, Fraud/Risk, Assessment, Settlement, Notification, Audit

## Main business flow
Claim intake creates case and evidence references; policy coverage is checked; workflow routes assessment; fraud signals may trigger review; approved amount is authorized for settlement; status is communicated to claimant.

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
Store evidence in encrypted object storage with metadata in relational DB; use workflow state transitions; separate automated recommendation from authorized human decision.
