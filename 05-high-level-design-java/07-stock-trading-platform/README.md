# Stock Trading Platform

## Business problem
Accept, validate, route and track orders while maintaining strict controls around order state, market connectivity and audit.

## Actors
Investor, broker/dealer, risk engine, exchange/broker venue, compliance operator

## Core components
Trading API, Identity & Entitlements, Pre-trade Risk, Order Management, Venue Gateway, Market Data Adapter, Execution Processor, Position Service, Audit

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
