# Microservices Patterns

## Purpose
A practical reference for selecting, implementing and reviewing microservices in enterprise systems.

## Pattern catalogue
- **API Gateway**
- **Backend for Frontend (BFF)**
- **Database per Service**
- **Strangler Fig**
- **Saga**
- **Service Discovery**
- **Decomposition by Business Capability**

## Running case study
A digital banking platform decomposes customer, account, payment and notification capabilities into independently owned services. Each service owns its data and exposes APIs or events. Use an API gateway for north-south policy enforcement, BFF only when channels need distinct aggregation, and Saga for cross-service workflows.

## Contents
- `diagrams/` — editable Draw.io reference diagram
- `mermaid/` — text-based diagram source
- `documentation/` — overview, trade-offs, implementation guidance and ADR
- `examples/` — Java/Spring-oriented implementation sketch where applicable

## Review questions
1. What business capability or failure mode does the pattern address?
2. What consistency, latency, availability and operational trade-offs does it introduce?
3. What is the failure and recovery behavior?
4. How are security, observability, capacity and ownership handled?
5. What simpler alternative was considered?
