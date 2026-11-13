# Order Management System

## Business problem
Coordinate order lifecycle across channels, inventory, payment, warehouse and customer notifications with traceable state transitions.

## Actors
Customer, sales channel, order operator, warehouse, payment service

## Core components
Order API, Order Domain Service, Workflow Coordinator, Inventory Adapter, Payment Adapter, Fulfilment Adapter, Event Publisher, Query Projection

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
