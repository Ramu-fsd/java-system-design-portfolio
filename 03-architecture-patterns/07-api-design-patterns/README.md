# API Design Patterns

## Purpose
A practical reference for selecting, implementing and reviewing api design in enterprise systems.

## Pattern catalogue
- **Resource-Oriented REST**
- **Idempotency Key**
- **Pagination and Filtering**
- **API Versioning**
- **Optimistic Concurrency / ETag**
- **Request Validation**
- **API Composition**

## Running case study
A transfer API accepts an idempotency key and client request identifier. It validates authorization and business constraints, returns a stable operation resource, and supports pagination for transaction history. Version contracts deliberately and publish deprecation windows.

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
