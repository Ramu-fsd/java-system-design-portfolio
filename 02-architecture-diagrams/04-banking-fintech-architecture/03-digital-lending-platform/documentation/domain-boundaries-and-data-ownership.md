# Digital Lending Platform — Domain Boundaries and Data Ownership

## Candidate service boundaries
- **Applicant / Partner Portal** — capability / integration / platform boundary.
- **Loan Application API** — capability / integration / platform boundary.
- **KYC / Document Verification** — capability / integration / platform boundary.
- **Credit Bureau / Data Partners** — capability / integration / platform boundary.
- **Underwriting & Decision Engine** — capability / integration / platform boundary.
- **Loan Origination Service** — capability / integration / platform boundary.
- **Core Loan / Ledger System** — capability / integration / platform boundary.
- **Kafka Workflow Events** — capability / integration / platform boundary.
- **Application & Decision Store** — authoritative or domain-owned persistence.
- **Decision Audit / Reporting** — capability / integration / platform boundary.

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
Keep model inputs, decision outcomes, policy versions and human overrides auditable. Separate application/origination workflow from the authoritative loan account and financial posting system.
