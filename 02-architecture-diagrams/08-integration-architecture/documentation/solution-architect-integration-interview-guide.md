# Solution Architect — Integration Interview Guide

## 1. When do you choose REST versus Kafka?
REST suits immediate request/response decisions. Kafka suits asynchronous decoupling, fan-out and event-driven workflows. Consider latency, coupling, consistency, ordering and recovery.

## 2. How do you avoid duplicate payment execution after timeout?
Use a stable idempotency/reference key. Query provider status after an ambiguous outcome and reconcile before resubmission. Keep the ledger authoritative.

## 3. What belongs in an API gateway?
Common edge concerns such as routing, throttling, token checks and API analytics. Business and object-level authorization remain in the owning service.

## 4. How do you guarantee reliable event publication?
Use transactional outbox or CDC, governed schemas and idempotent consumers. Monitor lag, failures and DLQ; provide replay and reconciliation.

## 5. How do you integrate a legacy SOAP system?
Use an adapter/anti-corruption layer, map semantics and errors, secure the network boundary, define timeouts and retry behavior, and isolate consumers from legacy schemas.

## 6. How do you handle partner rate limits?
Apply quotas, bounded concurrency, backpressure, retry-after handling and circuit breakers. Avoid retry storms.

## 7. How do you design a BFF?
Use it for client-specific aggregation and response shaping, keep domain rules in services, and measure the additional latency and availability dependency.

## 8. What integration NFRs matter?
Throughput, p95/p99 latency, availability, timeout budget, delivery semantics, ordering, duplicate tolerance, replay, RPO/RTO, security and observability.
