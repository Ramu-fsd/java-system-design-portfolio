# 14. System Design Case Studies

## Purpose

This section applies the concepts from Sections 01–13 to realistic system-design problems. Each case study follows a repeatable architect-level structure:

1. Clarify functional requirements and scope.
2. Define assumptions, scale, and critical user journeys.
3. Identify NFRs and measurable SLOs.
4. Draw a high-level architecture (HLD).
5. Explain service boundaries and data ownership.
6. Define APIs, events, and persistence choices.
7. Address consistency, idempotency, and transaction boundaries.
8. Explain scaling, availability, security, and observability.
9. Walk through failure scenarios and recovery.
10. Discuss trade-offs and alternatives.

The numerical targets in these examples are illustrative starting points, not universal recommendations. Validate them with product, risk, security, compliance, and operations stakeholders.

## Case studies

| Case study | Main architecture challenges |
|---|---|
| [01. Banking Payment Processing](01-banking-payment-processing.md) | Idempotency, ledger integrity, asynchronous processing, settlement and reconciliation |
| [02. Digital Wallet and Money Transfer](02-digital-wallet-and-money-transfer.md) | Wallet balances, holds, double-entry ledger, concurrency and transfer state |
| [03. Account and Transaction Management](03-account-and-transaction-management.md) | Account lifecycle, transaction history, read models, authorization and audit |
| [04. Order Management System](04-order-management-system.md) | Order lifecycle, inventory reservation, payment coordination and Saga |
| [05. Notification Platform](05-notification-platform.md) | Multi-channel delivery, preference management, retries, deduplication and provider limits |
| [06. URL Shortener and High-Traffic API Platform](06-url-shortener-and-high-traffic-api-platform.md) | Read-heavy scaling, key generation, caching, abuse prevention and analytics |

## How to present a case study in an interview

Use this sequence rather than jumping directly into boxes and arrows:

### 1. Clarify scope
Ask about users, business outcomes, critical workflows, exclusions, expected scale, geographic scope, and compliance constraints.

### 2. Define requirements
Separate functional requirements from NFRs. State measurable targets for availability, latency, throughput, durability, consistency, RTO, and RPO where applicable.

### 3. Estimate scale
Show assumptions and calculations. Identify peak-to-average ratio, storage growth, retention, concurrency, and downstream limits.

### 4. Draw HLD
Start with clients, edge/security, application services, messaging, data stores, external dependencies, and operational telemetry. Add detail only when it helps explain a decision.

### 5. Explain critical flows
Walk through success, duplicate request, timeout/unknown outcome, dependency failure, retry, and recovery.

### 6. Defend trade-offs
Explain why a database, cache, broker, consistency model, deployment topology, and communication pattern were selected. Mention viable alternatives and their costs.

## Cross-case architecture review

For every design, explicitly answer:

- What is the authoritative source of truth?
- Which operations require strong consistency?
- Where is eventual consistency acceptable?
- How are duplicate requests and messages handled?
- What happens when a timeout occurs after a downstream side effect?
- How are data access and service-to-service calls authorized?
- What is the behavior during partial dependency failure?
- How are SLOs, business outcomes, and technical health measured?
- How are schema changes and deployments kept backward compatible?
- How are backups, restore, failover, and reconciliation tested?

## Important financial-system design rules

- Do not treat a cache as the authoritative ledger.
- Do not assume a timeout proves that a financial operation failed.
- Do not blindly retry a non-idempotent money movement.
- Kafka delivery guarantees do not make arbitrary external side effects exactly-once.
- Model payment/order/transfer state transitions explicitly.
- Use durable records, idempotency, reconciliation, audit controls, and controlled replay.
- Keep customer-facing acceptance separate from downstream completion or settlement.
