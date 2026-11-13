# Payment Gateway & Orchestration — Domain Boundaries and Data Ownership

## Candidate service boundaries
- **Merchant Systems** — capability / integration / platform boundary.
- **API Gateway / WAF** — capability / integration / platform boundary.
- **Gateway API** — capability / integration / platform boundary.
- **Payment Router** — capability / integration / platform boundary.
- **Risk & Fraud** — capability / integration / platform boundary.
- **Acquirer / Processor** — capability / integration / platform boundary.
- **Internal Ledger** — capability / integration / platform boundary.
- **Kafka Events** — capability / integration / platform boundary.
- **Payment State + Outbox** — authoritative or domain-owned persistence.
- **Settlement Reconciliation** — capability / integration / platform boundary.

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
Model authorization, capture, void, refund, settlement and chargeback as separate states. An upstream timeout can leave the processor outcome unknown; use processor inquiry and reconciliation before resubmitting.
