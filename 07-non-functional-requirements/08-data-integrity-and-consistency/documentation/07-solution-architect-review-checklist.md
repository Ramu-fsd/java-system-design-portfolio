# Solution Architect Review Checklist — Data Integrity and Consistency

- [ ] Business journey and criticality documented.
- [ ] NFR statements measurable and testable.
- [ ] Workload, data volume, peak, burst, and growth assumptions recorded.
- [ ] Measurement boundary and dependency map clear.
- [ ] Failure modes and degraded behavior documented.
- [ ] Security, privacy, audit, and data correctness reviewed.
- [ ] Recovery paths and operational ownership defined.
- [ ] Test evidence demonstrates agreed targets.
- [ ] Residual risks and exceptions have named approvers.

## Topic prompts
- Identify system of record for each data domain and define ownership boundaries.
- Specify transaction boundaries, isolation needs, uniqueness, referential integrity, and invariants.
- Define consistency expectations for read-after-write, cross-service workflows, caches, and search indexes.
- Use outbox/CDC or equivalent reliable publication patterns for database-to-event consistency.
- Define reconciliation, replay, duplicate handling, retention, archival, and restore validation.
