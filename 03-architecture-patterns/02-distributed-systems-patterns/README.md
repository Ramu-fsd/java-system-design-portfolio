# Distributed Systems Patterns

## Purpose
A practical reference for selecting, implementing and reviewing distributed systems in enterprise systems.

## Pattern catalogue
- **CAP theorem and consistency choices**
- **Eventual Consistency**
- **CQRS**
- **Event Sourcing**
- **Leader/Follower Replication**
- **Distributed Locking**
- **Idempotency**

## Running case study
A payment workflow must balance availability, consistency and partition tolerance. Keep the authoritative ledger strongly consistent within its transaction boundary; use events and read models for eventually consistent customer views. Avoid distributed locks when partitioning or single-writer ownership can solve the problem.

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
