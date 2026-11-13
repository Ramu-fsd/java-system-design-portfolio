# Digital Banking Platform — Domain Boundaries and Data Ownership

## Candidate service boundaries
- **Web / Mobile Channels** — capability / integration / platform boundary.
- **WAF / API Gateway** — capability / integration / platform boundary.
- **Identity & Access** — capability / integration / platform boundary.
- **Customer & Account Services** — capability / integration / platform boundary.
- **Payment Orchestration** — capability / integration / platform boundary.
- **Fraud / AML Screening** — capability / integration / platform boundary.
- **Core Ledger / Core Banking** — capability / integration / platform boundary.
- **Kafka Event Platform** — capability / integration / platform boundary.
- **Domain Data Stores** — authoritative or domain-owned persistence.
- **Audit / Observability** — capability / integration / platform boundary.

## Ownership rules
- Each domain service owns its write model and schema.
- Other services access data through APIs, events or governed read models; no cross-service table writes.
- Identify the authoritative system for every financial and customer record before implementation.
- Caches and search indexes are derived data, never the authoritative financial record.
- Record data lineage, retention, classification and access ownership.

## Financial correctness questions
1. Which component is the book of record?
2. What transaction boundary guarantees atomic debit/credit posting?
3. What is the idempotency scope and retention period?
4. How are ambiguous timeouts queried safely?
5. Which external records are reconciled, at what cadence, and by whom?
6. How are corrections represented without mutating posted financial history?

## Domain-specific focus
Keep the core ledger authoritative for booked balances. The digital channel should not calculate authoritative balances from stale caches. Payment state and ledger posting are distinct; reconcile them.
