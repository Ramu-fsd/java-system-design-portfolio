# Data Integrity and Consistency

## Purpose
Protect correctness, durability, traceability, and business invariants across databases, caches, and event-driven workflows.

## Key architecture considerations
- Identify system of record for each data domain and define ownership boundaries.
- Specify transaction boundaries, isolation needs, uniqueness, referential integrity, and invariants.
- Define consistency expectations for read-after-write, cross-service workflows, caches, and search indexes.
- Use outbox/CDC or equivalent reliable publication patterns for database-to-event consistency.
- Define reconciliation, replay, duplicate handling, retention, archival, and restore validation.

## Real-world example
A transfer may use a ledger as the source of truth and publish events through an outbox. Consumers must be idempotent; Redis should be treated as a cache, not the financial system of record.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
