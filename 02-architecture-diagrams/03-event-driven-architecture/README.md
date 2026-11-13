# Event-Driven Architecture Portfolio

A collection of architect-level event-driven architecture case studies for banking, commerce, trading, IoT, and insurance domains.

## Case studies
1. [Banking Payment Events](01-banking-payment-events/README.md) — payment lifecycle, ledger posting, idempotency, outbox, reconciliation.
2. [E-commerce Order Events](02-ecommerce-order-events/README.md) — order orchestration, inventory reservation, payment, shipping, saga.
3. [Trading and Market Data](03-trading-market-data-events/README.md) — market-data ingestion, partitioning, fan-out, replay, low-latency considerations.
4. [IoT Telemetry Platform](04-iot-telemetry-events/README.md) — device ingestion, telemetry streams, windowing, alerting, retention.
5. [Insurance Claims Events](05-insurance-claims-events/README.md) — claims lifecycle, workflow events, fraud signals, auditability.

## Shared architecture principles
- Events represent immutable facts that have happened; commands request work.
- Use domain events for business meaning, not merely database row-change notifications.
- Design for at-least-once delivery: idempotent consumers, deduplication, retry limits, and dead-letter handling.
- Use the transactional outbox (or CDC where appropriate) to bridge database commits and broker publication.
- Ordering is only guaranteed within a partition/key scope; choose keys based on aggregate ownership and throughput.
- Schema compatibility and event evolution are governance concerns, not afterthoughts.
- Kafka is a durable event log and streaming platform; it does not make distributed business transactions exactly-once by itself.

## Suggested technology mapping
- Java 21 + Spring Boot / Spring Kafka for producers and consumers.
- Apache Kafka / Confluent Platform for topics, partitions, replication, schema registry, and stream processing.
- PostgreSQL or Oracle for authoritative transactional data; Redis only for cache / short-lived coordination.
- OpenShift on AWS (ROSA) for container workloads; Jenkins pipelines for build, test, security scans, and deployment.
- Vault for secrets, internal PKI / mTLS for service identity, Splunk and metrics/tracing for operations.

Technology choices are examples. Validate them against organizational standards and workload requirements.

## How to use this portfolio
Read the overview, inspect the Draw.io and Mermaid diagrams, then review contracts, delivery semantics, security, NFRs, and ADRs. Be ready to explain trade-offs and failure scenarios in an architecture review.

## Important
These are reference designs, not production-ready deployment manifests or runnable Spring Boot applications. Capacity numbers, retention, RTO/RPO, and latency targets must be validated with product owners, platform teams, security, and performance testing.
