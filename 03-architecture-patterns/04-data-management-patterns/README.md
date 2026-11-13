# Data Management Patterns

## Purpose
A practical reference for selecting, implementing and reviewing data management in enterprise systems.

## Pattern catalogue
- **Transactional Outbox**
- **Change Data Capture (CDC)**
- **Cache-Aside**
- **Read Replica**
- **Materialized View**
- **Polyglot Persistence**
- **Data Ownership**

## Running case study
An account service commits a ledger-side business change and an outbox record in one database transaction. A relay publishes the event to Kafka. Consumers are idempotent and maintain projections. Redis may accelerate reads but is never the financial system of record.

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
