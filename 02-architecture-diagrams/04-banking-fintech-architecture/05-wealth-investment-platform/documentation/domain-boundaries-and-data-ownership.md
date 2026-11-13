# Wealth & Investment Platform — Domain Boundaries and Data Ownership

## Candidate service boundaries
- **Investor Portal / Advisor UI** — capability / integration / platform boundary.
- **Investment API** — capability / integration / platform boundary.
- **Identity / Suitability** — capability / integration / platform boundary.
- **Portfolio Service** — capability / integration / platform boundary.
- **Order Management** — capability / integration / platform boundary.
- **Market Data Provider** — capability / integration / platform boundary.
- **Broker / Exchange** — capability / integration / platform boundary.
- **Custodian / Fund Admin** — capability / integration / platform boundary.
- **Kafka Investment Events** — capability / integration / platform boundary.
- **Portfolio & Order Stores** — authoritative or domain-owned persistence.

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
Keep order intent, execution, settlement and portfolio positions distinct. Market data is time-sensitive and must carry source and timestamp metadata. Custodian statements and internal projections need reconciliation.
