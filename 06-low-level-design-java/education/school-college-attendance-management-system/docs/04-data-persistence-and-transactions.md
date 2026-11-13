# Data persistence and transaction design — Student attendance management

## Logical data model
A production relational model would typically contain a `attendance` aggregate table with:
- Primary key `id`.
- Business attributes `studentId`, `classId`, `attendanceDate`.
- `status`, `created_at`, `updated_at`.
- `version` for optimistic concurrency.
- Optional audit/history table for lifecycle changes.

## Constraints and indexes
- Primary key on `id`.
- Indexes based on actual lookup patterns, not speculative indexing.
- Unique constraints for business keys where the domain requires uniqueness.
- Check constraints for valid state values where supported.

## Transaction boundary
Creation and state transition must be atomic. For concurrent updates, use optimistic locking (`version`) or a carefully scoped pessimistic lock. Do not rely on an in-memory `ConcurrentHashMap` for cross-instance consistency.

## Events
If a state change must publish an event, use a transactional outbox or CDC. Avoid a dual write that commits the database and publishes to Kafka independently without recovery.

## Retention
Define retention, archival, deletion and audit requirements according to the domain and applicable regulation.
