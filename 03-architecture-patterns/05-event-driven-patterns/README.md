# Event-Driven Patterns

## Purpose
A practical reference for selecting, implementing and reviewing event-driven in enterprise systems.

## Pattern catalogue
- **Publish/Subscribe**
- **Competing Consumers**
- **Event-Carried State Transfer**
- **Claim Check**
- **Dead Letter Queue**
- **Event Replay**
- **Schema Evolution**

## Running case study
A payment service publishes PaymentInitiated and PaymentSettled events to Kafka. Partition by a stable business key when per-entity ordering matters. Use schema governance, bounded retries, DLQ ownership and replay procedures. Do not promise end-to-end exactly-once across a database and Kafka without a specific transaction design.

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
