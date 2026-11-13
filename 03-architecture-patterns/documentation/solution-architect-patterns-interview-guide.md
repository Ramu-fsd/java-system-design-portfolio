# Solution Architect — Architecture Patterns Interview Guide

## How to answer
For each pattern: define the problem, explain the flow, give a banking/fintech example, discuss alternatives, state failure modes, quantify NFR implications, and explain operations and security.

## High-value discussion prompts
1. When would you choose a modular monolith over microservices?
2. Explain Saga choreography vs orchestration and compensation limits.
3. How do Outbox and CDC avoid dual-write problems?
4. Where is eventual consistency acceptable in a banking platform?
5. How do idempotency keys prevent duplicate transfer initiation?
6. How do timeout, retry, circuit breaker and bulkhead work together?
7. When is CQRS justified, and what is the cost of maintaining projections?
8. How would you modernize a legacy platform using Strangler Fig?
9. How do OAuth/OIDC and mTLS solve different identity problems?
10. What operational signals prove that a pattern is working?

## Interview answer structure
Context → constraints → options → chosen pattern → flow → trade-offs → failure handling → security → NFRs → operations → measurable outcome.
