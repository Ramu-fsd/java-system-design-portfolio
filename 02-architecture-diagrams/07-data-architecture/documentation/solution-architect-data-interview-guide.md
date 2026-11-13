# Solution Architect — Data Architecture Interview Guide

## 1. How do you establish data ownership in microservices?
Assign domain ownership and a system of record per entity. Other domains consume APIs, events or governed data products; they do not directly write another service's tables.

## 2. How do you guarantee DB and Kafka consistency?
Use the transactional outbox or CDC to bridge the database commit and event publication. Consumers remain idempotent because duplicates and retries are expected.

## 3. How do you choose a Kafka partition key?
Choose the business entity whose ordering must be preserved, such as accountId for account-level sequencing. Check cardinality, skew, hot keys and required consumer parallelism.

## 4. How would you design a banking ledger?
Use an authoritative transactional store, immutable balanced journal entries, atomic posting, strict invariants and compensating entries for corrections. Reconcile with external rails and downstream projections.

## 5. When would you choose DynamoDB over PostgreSQL?
When access patterns are known and key-based scale/availability characteristics fit; model partition and sort keys, indexes and conditional writes. Prefer relational storage when joins, constraints and multi-row transactions dominate.

## 6. How do you prevent analytics from affecting OLTP?
Use CDC/events or replicas into a separate analytical platform, isolate compute and storage, and define freshness objectives.

## 7. How do you handle schema evolution?
Version contracts, use compatibility checks in CI, coordinate consumers, support safe additive changes and maintain replay compatibility.

## 8. What data NFRs matter most?
Throughput, p95/p99 latency, freshness, availability, consistency, durability, RPO/RTO, retention, quality and cost.
