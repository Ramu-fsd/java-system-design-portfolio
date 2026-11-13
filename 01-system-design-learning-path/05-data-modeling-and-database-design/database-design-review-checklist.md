# Data Modeling and Database Design Review Checklist

## Domain model
- [ ] Business entities and lifecycle states are identified.
- [ ] Ownership and authoritative source are explicit.
- [ ] Relationships, cardinality, and invariants are documented.
- [ ] Access patterns and query volumes are understood.

## Schema and integrity
- [ ] Keys, foreign keys, unique constraints, and nullability are reviewed.
- [ ] Monetary precision, currency, and rounding rules are explicit.
- [ ] Concurrency-sensitive invariants are protected by database constraints.
- [ ] Schema changes have a migration and rollback strategy.

## Transactions and ledger
- [ ] Transaction boundaries are short and well-defined.
- [ ] Remote calls are not performed inside long-running DB transactions.
- [ ] Idempotency and duplicate command handling are addressed.
- [ ] Ledger postings balance according to the approved accounting model.
- [ ] Posted entries are immutable; corrections are traceable.
- [ ] Balance definitions and projection consistency are explicit.
- [ ] Reconciliation with external systems is designed.

## Performance and scale
- [ ] Indexes match measured query patterns.
- [ ] Query plans and actual row counts are reviewed.
- [ ] Pagination and batch sizes are bounded.
- [ ] Partitioning/sharding is justified by measured constraints.
- [ ] Replica lag and cache staleness are handled.
- [ ] Connection and transaction limits are understood.

## Lifecycle and operations
- [ ] Retention, archival, legal hold, and deletion rules are approved.
- [ ] Sensitive data is minimized, encrypted, and access-controlled.
- [ ] Backups and point-in-time recovery are configured.
- [ ] Restore and reconciliation exercises are tested.
- [ ] Audit and data-lineage requirements are met.
