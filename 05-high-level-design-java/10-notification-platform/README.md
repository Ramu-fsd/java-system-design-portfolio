# Notification Platform

## Business problem
Deliver transactional and operational notifications across email, SMS, push and webhook channels with preferences, retries and delivery visibility.

## Actors
Product services, customer, channel provider, operations

## Core components
Notification API, Template Service, Preference Service, Routing/Policy, Kafka, Channel Workers, Provider Adapters, Delivery Status, DLQ Replay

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
