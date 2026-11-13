# Banking Data Architecture

## 1. Design principles

- Every domain service owns its operational data model.
- Financial postings are authoritative, durable and transactionally consistent.
- A service must not read or write another service's database tables directly.
- Events communicate committed business facts; APIs support synchronous queries and commands.
- Redis is a disposable cache, never the ledger system of record.
- Analytical and search read models are derived and may be eventually consistent.
- Data classification, retention, residency and access are defined by bank policy.

## 2. Data ownership

| Capability | Owner | Illustrative persistence | Notes |
|---|---|---|---|
| Customer profile | Customer Service | PostgreSQL | PII classification, consent and retention controls |
| Onboarding / KYC workflow | KYC Service | PostgreSQL + protected object storage references | Evidence storage governed separately |
| Payment workflow | Payment Service | PostgreSQL | Request state, idempotency record and workflow status |
| Ledger postings | Ledger Service | PostgreSQL in this reference | ACID journal; immutable posted entries |
| Existing core accounts | Core Banking / Account Adapter | Oracle | Existing authoritative system in this example |
| Transaction query projection | Query Service | PostgreSQL read model | Derived from events; not authoritative |
| Hot read cache | Owning service | Redis | TTL and invalidation; rebuildable |
| Event distribution | Platform / domain ownership | Kafka | Durable event stream within configured retention |

The Oracle and PostgreSQL roles must be clarified in a real bank. If Oracle is the authoritative ledger, do not create a competing authoritative PostgreSQL ledger. In this reference design, PostgreSQL is the ledger store and Oracle represents an existing core-banking account system accessed through an adapter.

## 3. Database-per-service

Each service owns its schema, migrations, credentials and lifecycle. Database-per-service does not necessarily mean one physical database server per service; separate databases or schemas on shared infrastructure may be used if isolation, access and operational requirements are met.

Rules:
- no cross-service table joins;
- no shared write credentials;
- no direct cross-service SQL;
- expose APIs or publish events for data needed by other services;
- use CDC or event-driven projections only with explicit ownership and governance.

## 4. Ledger data model

A simplified ledger model includes:
- `account`: account identity, currency and status reference;
- `transfer`: transfer workflow identity and idempotency metadata;
- `journal_entry`: immutable debit / credit entries;
- `outbox_event`: event record committed with the journal transaction.

For a simple same-currency internal transfer:
- create one debit entry for the source account;
- create one credit entry for the destination account;
- enforce equal debit and credit totals for the journal;
- commit both entries and the outbox event atomically;
- enforce uniqueness for transfer posting references;
- use compensating entries for reversals.

A production ledger also needs chart-of-accounts rules, holds, available vs ledger balance, pending entries, account sequencing, multi-currency FX handling, posting dates, value dates, audit, reconciliation, concurrency control and formal accounting controls.

## 5. Concurrency and correctness

Potential approaches include:
- row-level locking of affected account/balance rows;
- deterministic lock ordering to reduce deadlocks;
- optimistic concurrency with version columns;
- unique constraints on transfer / posting references;
- serializable isolation for selected critical operations after evaluating contention and throughput.

Do not assume a read-then-write balance check is safe under concurrency. The authoritative balance validation and posting must be protected within a transaction or a formally designed reservation/hold workflow.

## 6. Redis caching

Suitable examples:
- customer display profile with short TTL;
- non-authoritative account summary projection;
- reference data such as branch or product metadata;
- rate-limit counters where the design explicitly supports the chosen consistency model.

Avoid caching as the authority for:
- available balance used to approve a debit;
- ledger journal entries;
- final transfer status without authoritative verification;
- authorization decisions that can become stale in a security-sensitive way.

Define cache-aside behavior, TTL, invalidation, stampede protection, stale-data policy, eviction monitoring and fail-open/fail-closed behavior per use case.

## 7. Kafka and data integration

Publish domain events such as:
- `TransferPosted`
- `TransferRejected`
- `CustomerProfileUpdated`
- `KycStatusChanged`

Use a transactional outbox to ensure the database commit and event record are atomic. The relay may publish duplicates, so consumers use stable event IDs and idempotent processing. Schema evolution must be compatible and governed. Avoid putting unnecessary PII or account details into event payloads.

Kafka is not a substitute for the database transaction that posts the ledger.

## 8. CQRS and read models

The write model enforces business invariants and commits authoritative changes. Read projections are asynchronously updated from events and optimized for query patterns.

For example:
- Ledger Service owns the authoritative journal.
- A Transaction Query Service consumes posting events and builds a customer-facing transaction history projection.
- The UI may show projection freshness or a pending state.
- A high-risk decision must query the authoritative source, not rely on a lagging projection.

CQRS is useful where read and write workloads or data shapes differ; it is not mandatory for every service.

## 9. Partitioning and indexing

Possible strategies:
- partition large journal tables by posting date or another operationally justified key;
- include tenant/account/time access patterns in index design;
- use composite indexes matching selective predicates and sort order;
- archive data according to retention and legal-hold policy;
- validate partition pruning, index bloat, vacuum, statistics and query plans.

Do not select a partition key solely because it is easy. Consider uniqueness constraints, hot partitions, cross-partition queries, retention and operational maintenance.

## 10. Backup, recovery and reconciliation

- Use point-in-time recovery and encrypted backups.
- Test restore, failover and consistency verification.
- Define RPO and RTO per data domain.
- Reconcile ledger postings against core banking and external payment records.
- Preserve immutable audit evidence and controlled correction workflows.
- Ensure event replay does not create duplicate business effects.

## 11. Key architecture trade-offs

| Decision | Benefit | Cost / risk |
|---|---|---|
| Service-owned databases | Independent evolution and access boundaries | Cross-service queries become distributed |
| PostgreSQL ledger store | Strong ACID transactions and relational constraints | Requires rigorous ledger design and operational controls |
| Oracle core adapter | Isolates legacy model | Adds integration latency and failure modes |
| Redis cache | Lower read latency | Staleness, invalidation and cache stampedes |
| Kafka events | Decoupling and replay | Eventual consistency and duplicate handling |
| CQRS projections | Query-optimized views | Projection lag and rebuild complexity |
