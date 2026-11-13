# Data Architecture Decisions

## ADR-DATA-001: Service-owned data

**Decision:** Each domain service owns its persistence model and controls access through APIs/events.

**Reason:** Preserves bounded contexts and reduces schema coupling.

**Trade-off:** Cross-domain queries require API composition or read projections.

## ADR-DATA-002: Authoritative ledger and immutable postings

**Decision:** Ledger Service owns the authoritative journal; posted entries are immutable and corrected with compensating entries.

**Reason:** Preserves financial auditability and accounting invariants.

**Trade-off:** Requires rigorous posting, reversal, reconciliation and operational procedures.

## ADR-DATA-003: Transactional outbox

**Decision:** Persist the outbox event in the same ACID transaction as the ledger journal.

**Reason:** Prevents the database/Kafka dual-write gap.

**Trade-off:** Relay and consumers must tolerate duplicate publication and delivery.

## ADR-DATA-004: Redis is a disposable cache

**Decision:** Redis stores rebuildable, non-authoritative data only.

**Reason:** Keeps financial correctness anchored in durable systems of record.

**Trade-off:** Cache invalidation, stale reads and fallback behavior must be explicitly designed.

## ADR-DATA-005: CQRS only where justified

**Decision:** Introduce read projections for query-heavy use cases such as transaction history, not automatically for every service.

**Reason:** Separates query optimization from authoritative write invariants.

**Trade-off:** Projection lag, replay, rebuild and schema evolution require operations ownership.
