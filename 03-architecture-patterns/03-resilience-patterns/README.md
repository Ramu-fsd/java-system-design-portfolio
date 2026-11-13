# Resilience Patterns

## Purpose
A practical reference for selecting, implementing and reviewing resilience in enterprise systems.

## Pattern catalogue
- **Circuit Breaker**
- **Retry with Exponential Backoff and Jitter**
- **Timeout**
- **Bulkhead**
- **Rate Limiting**
- **Load Shedding**
- **Fallback**
- **Health Checks**

## Running case study
A payment orchestration service calls external payment rails. Bound every call with timeouts, retry only transient failures and only when the operation is safe, isolate provider pools with bulkheads, and open a circuit when a dependency is unhealthy. Do not use a fallback that fabricates a successful payment result.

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
