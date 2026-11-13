# Banking Microservices Platform

**Domain:** Banking / Fintech

A digital banking platform for customer, account, payment, transfer and ledger capabilities.

## Main capabilities and services

- **Customer Service:** Customer profile and KYC references
- **Account Service:** Account status and account query APIs
- **Payment Service:** Transfer initiation and payment lifecycle
- **Ledger Service:** Authoritative immutable postings and balance invariants
- **Notification Service:** Email/SMS/push delivery
- **Fraud/Risk Adapter:** Risk decision integration

## Critical workflow

Client submits transfer with an idempotency key. Payment validates authorization and business rules, then requests a ledger posting. Ledger commits balanced entries and an outbox record atomically. An outbox relay publishes TransferPosted; consumers process at least once and deduplicate.

## Architecture artifacts

- `diagrams/high-level-architecture.drawio` — editable diagrams.net architecture.
- `diagrams/component-architecture.drawio` — service and data ownership view.
- `mermaid/high-level-architecture.mmd` — Mermaid architecture source.
- `documentation/architecture-overview.md` — architecture narrative.
- `documentation/service-boundaries-and-data-ownership.md` — service responsibilities and data ownership.
- `documentation/api-and-event-contracts.md` — illustrative API/event contracts.
- `documentation/architecture-decisions.md` — ADRs and trade-offs.
- `documentation/nfr-security-and-operations.md` — NFR, security and operations.

## Key failure scenarios

Duplicate posting, ambiguous timeout after commit, outbox backlog, ledger lock contention, fraud/risk dependency outage

## Important design position

Ledger is the financial system of record. Payment never writes ledger tables directly. Redis is not a balance authority. A transfer timeout is resolved by querying the original transfer/idempotency reference, not by creating a new transfer.

This is an illustrative architecture case study, not a production blueprint. Validate domain rules, data ownership, target SLOs, security controls, capacity and platform capabilities before implementation.
