# Enterprise Application Patterns

## Purpose
A practical reference for selecting, implementing and reviewing enterprise application in enterprise systems.

## Pattern catalogue
- **Layered Architecture**
- **Hexagonal / Ports and Adapters**
- **Clean Architecture**
- **Modular Monolith**
- **Domain-Driven Design**
- **Repository Pattern**
- **Dependency Injection**

## Running case study
A banking domain starts as a modular monolith or a set of bounded contexts with explicit application, domain and infrastructure boundaries. Extract services only when independent deployment, scaling, ownership or fault isolation justifies the operational cost.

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
