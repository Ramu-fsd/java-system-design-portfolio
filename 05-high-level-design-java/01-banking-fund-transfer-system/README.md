# Banking Fund Transfer System

## Business problem
Securely transfer funds between customer accounts with strong ledger correctness, idempotency, auditability and operational controls.

## Actors
Retail customer, corporate channel, operations analyst, fraud/risk service

## Core components
API Gateway, Identity Adapter, Transfer Service, Account Service, Ledger Service, Limits & Fraud Service, Notification Service, Reconciliation Worker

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
