# Card Issuing & Processing — Domain Boundaries and Data Ownership

## Candidate service boundaries
- **Cardholder / Merchant Channels** — capability / integration / platform boundary.
- **Issuer API / Switch** — capability / integration / platform boundary.
- **Card Lifecycle Service** — capability / integration / platform boundary.
- **Authorization & Limits** — capability / integration / platform boundary.
- **Card Network / Processor** — capability / integration / platform boundary.
- **Issuer Ledger** — capability / integration / platform boundary.
- **Kafka Card Events** — capability / integration / platform boundary.
- **Fraud Engine** — capability / integration / platform boundary.
- **Card / Limit Store** — authoritative or domain-owned persistence.
- **Clearing / Disputes / Ops** — capability / integration / platform boundary.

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
Authorization decisions have strict latency and availability needs. Distinguish authorization holds from clearing and final ledger postings. Protect PAN and sensitive authentication data according to applicable card-data standards.
