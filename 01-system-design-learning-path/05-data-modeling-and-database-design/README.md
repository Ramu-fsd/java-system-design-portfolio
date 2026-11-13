# 05 — Data Modeling and Database Design

This module explains how to design data structures and persistence boundaries for enterprise systems, with special attention to banking workloads. It covers relational modelling, transaction boundaries, indexing, query performance, partitioning, data lifecycle, and ledger-specific correctness.

The examples are design exercises. Actual banking ledger rules, accounting treatment, retention, and regulatory controls must be confirmed with the institution's domain, finance, risk, and compliance teams.

## Learning objectives

- Translate business concepts into entities, relationships, constraints, and access patterns.
- Apply normalization while recognizing when read models or denormalization are justified.
- Design transaction boundaries and understand ACID properties.
- Choose indexes based on query patterns and execution plans.
- Identify when partitioning, archival, or read replicas are useful.
- Understand why financial ledgers need stronger invariants than ordinary CRUD tables.
- Design for auditability, reconciliation, retention, and recovery.

## 1. Start with business concepts and access patterns

Do not begin by creating tables from UI screens. Identify:
- Business entities and their lifecycle.
- Ownership and authoritative source for each entity.
- Relationships and cardinality.
- Invariants and uniqueness rules.
- Read and write access patterns.
- Transaction boundaries.
- Retention, audit, and privacy requirements.

Example banking entities:
- Customer
- Account
- Account holder / account relationship
- Payment instruction
- Ledger account
- Journal entry
- Journal posting
- Beneficiary
- Payment status history

An account, a payment instruction, and a ledger posting are different business concepts. Avoid collapsing them into one generic transaction table.

## 2. Relational modelling and normalization

### Normalization

- **1NF:** attributes contain atomic values; avoid repeating groups.
- **2NF:** non-key attributes depend on the whole candidate key.
- **3NF:** non-key attributes do not depend transitively on a key.

Normalization reduces update anomalies and improves data integrity. It does not mean every query must join many tables regardless of workload.

### Example logical model

```text
CUSTOMER
  customer_id (PK)
  customer_status
  created_at

ACCOUNT
  account_id (PK)
  account_type
  currency
  account_status
  opened_at

ACCOUNT_HOLDER
  account_id (FK)
  customer_id (FK)
  relationship_type
  (account_id, customer_id) unique

PAYMENT
  payment_id (PK)
  source_account_id
  beneficiary_id
  amount
  currency
  idempotency_scope
  idempotency_key
  status
  created_at

JOURNAL_ENTRY
  journal_entry_id (PK)
  business_reference
  posting_date
  created_at

JOURNAL_POSTING
  posting_id (PK)
  journal_entry_id (FK)
  ledger_account_id
  debit_amount
  credit_amount
  currency
```

This is a conceptual starting point, not a complete production schema. Add domain-specific constraints, lifecycle attributes, audit metadata, and referential-integrity decisions.

## 3. Database constraints and data integrity

Use database constraints to protect invariants that must hold even when multiple application instances write concurrently.

Common constraints:
- Primary keys for row identity.
- Foreign keys where referential integrity is required and operationally appropriate.
- Unique constraints for business uniqueness.
- `NOT NULL` for mandatory attributes.
- `CHECK` constraints for valid ranges and mutually exclusive values where supported.
- Appropriate numeric precision for monetary values.

For money:
- Avoid binary floating-point types for persisted monetary amounts.
- Define currency and scale explicitly.
- Use a suitable decimal/numeric representation or integer minor units according to currency and domain rules.
- Validate rounding, scale, and conversion rules centrally and consistently.

Application validation improves user feedback; it does not replace database constraints for concurrency-sensitive invariants.

## 4. ACID and transaction boundaries

- **Atomicity:** all operations in a transaction commit or roll back together.
- **Consistency:** transactions preserve defined invariants.
- **Isolation:** concurrent transactions behave according to the chosen isolation level.
- **Durability:** committed data survives the failures covered by the database's durability model.

For a single-database operation, keep the transaction focused:
1. Validate the command and authorization.
2. Claim the idempotency key safely.
3. Apply the business state transition.
4. Persist the durable result and any outbox event in the same database transaction.
5. Commit.
6. Publish the outbox event asynchronously.

Do not hold database transactions open while waiting on remote HTTP calls or message-broker acknowledgements.

## 5. Banking ledger fundamentals

A financial ledger is not a normal CRUD balance table.

Typical design principles:
- Record financial movements as journal entries and postings.
- Use a balanced double-entry model where the accounting domain requires it.
- Enforce that debits and credits balance for each journal entry and currency according to the accounting model.
- Make posted entries immutable; corrections are normally represented by compensating/reversal entries, not destructive edits.
- Preserve business references and correlation identifiers.
- Record who/what initiated the posting and when.
- Reconcile ledger records with external payment rails and settlement records.
- Derive balances from postings or maintain controlled balance projections with reconciliation safeguards.

Illustrative double-entry example for a transfer of INR 1,000 between two internal customer accounts:

| Posting | Ledger account | Debit | Credit |
|---|---|---:|---:|
| 1 | Customer A liability | 1,000 | 0 |
| 2 | Customer B liability | 0 | 1,000 |
| **Total** | | **1,000** | **1,000** |

The debit/credit direction depends on the institution's chart of accounts and accounting perspective. The example only illustrates balancing, not a universal posting rule.

### Balance design

A displayed balance may be composed of:
- Posted/ledger balance.
- Pending debits or holds.
- Available balance.
- Pending credits, subject to product rules.

Define each balance precisely. Do not treat a cached balance as authoritative without a controlled consistency and reconciliation design.

## 6. Index design and query optimization

Indexes speed up selected reads but add write, storage, and maintenance costs.

Design indexes from actual query patterns:
- Equality predicates.
- Range predicates.
- Join columns.
- Sort order.
- Selectivity and cardinality.
- Data distribution and skew.

Example query:

```sql
SELECT payment_id, status, amount, currency, created_at
FROM payment
WHERE source_account_id = :accountId
  AND created_at >= :fromTime
  AND created_at < :toTime
ORDER BY created_at DESC, payment_id DESC
FETCH FIRST 50 ROWS ONLY;
```

A possible composite index begins with `source_account_id` followed by `created_at` and may include the tie-breaker `payment_id`, depending on database engine and query plan. Validate with `EXPLAIN` / `EXPLAIN ANALYZE`; do not assume an index is beneficial simply because a column appears in a WHERE clause.

Review:
- Full table scans and whether they are actually problematic.
- Estimated vs actual row counts.
- Join strategy and join cardinality.
- Sort and hash spills.
- Index-only/covering opportunities.
- Stale statistics.
- Locking and transaction duration.

## 7. Partitioning and sharding

### Partitioning

Partitioning divides a large logical table into manageable physical segments, often by time or key range/list.

Potential benefits:
- Partition pruning for queries with partition-key filters.
- Easier archival or retention operations.
- More manageable maintenance for very large tables.

Potential risks:
- Queries that omit the partition key may scan many partitions.
- Unique constraints and foreign keys can have engine-specific limitations.
- Poor key selection can create skew.
- Too many partitions can increase operational overhead.

### Sharding

Sharding distributes data across independent database nodes. It can increase write/storage capacity but introduces routing, cross-shard query, transaction, rebalancing, and operational complexity.

Do not introduce sharding before exhausting simpler options such as query/index tuning, vertical scaling, read replicas, partitioning, and workload isolation.

## 8. Read replicas, caching, and read models

- Read replicas can offload reads but may be eventually consistent.
- Caches reduce repeated reads but require explicit freshness and invalidation rules.
- CQRS read models can optimize query workloads but introduce projection lag and rebuild/replay requirements.

For each read path, define:
- Maximum acceptable staleness.
- Source of truth.
- Behavior during replica lag or cache outage.
- Whether a customer-visible operation requires read-after-write consistency.
- Reconciliation and repair strategy.

For payment status or account balances, decide carefully whether a stale read is acceptable and how the UI communicates pending or uncertain states.

## 9. Data lifecycle, audit, and privacy

Define policies for:
- Operational retention.
- Financial and audit retention.
- Archival format and retrieval time.
- Legal hold and deletion restrictions.
- Data minimization and masking.
- Encryption at rest and key rotation.
- Backup, restore, and point-in-time recovery.
- Data lineage and access auditing.

Retention periods are jurisdiction- and institution-specific. Do not copy a generic number into a production design without compliance approval.

## 10. Common database anti-patterns

- One shared database schema used by every microservice without clear ownership.
- Updating financial postings in place after they are posted.
- Storing monetary amounts as floating-point values.
- Adding indexes without checking query plans or write overhead.
- Using `SELECT *` for high-volume APIs.
- Unbounded result sets and unbounded batch transactions.
- Holding transactions open during remote service calls.
- Treating a read replica or cache as strongly consistent.
- Sharding prematurely.
- No backup restore or reconciliation test.

## 11. Architect-level interview questions

1. How do you convert a banking domain model into a relational schema?
2. Explain normalization and when denormalization may be justified.
3. How do you guarantee uniqueness under concurrent requests?
4. What is the difference between a payment instruction and a ledger posting?
5. Why should posted ledger entries be immutable?
6. How would you model a double-entry journal?
7. How do you choose a composite index for a high-volume account statement query?
8. How do you investigate a full table scan?
9. When would you use partitioning vs sharding?
10. What consistency issues can arise with read replicas?
11. How do you design a safe balance projection?
12. How do you plan retention, archival, and point-in-time recovery?

## Suggested hands-on deliverables

- `banking-logical-data-model.md`
- `relational-schema.sql`
- `indexing-and-query-plan-examples.md`
- `ledger-data-model.md`
- `partitioning-and-retention-strategy.md`
- `database-design-review-checklist.md`

## Next module

`06-caching-and-data-access-patterns` — cache-aside, write-through, write-behind, invalidation, stampede prevention, Redis patterns, and consistency decisions.
