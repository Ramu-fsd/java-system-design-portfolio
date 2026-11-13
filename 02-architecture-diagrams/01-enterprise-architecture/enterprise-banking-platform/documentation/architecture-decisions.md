# Architecture Decision Records (Summary)

## ADR-001: Service-owned data

**Decision:** Each domain service owns its persistence model and exposes APIs/events.

**Why:** Reduces coupling and allows independent evolution.

**Trade-off:** Cross-service queries require APIs, events or purpose-built read models; distributed workflows become more complex.

## ADR-002: Kafka for domain events

**Decision:** Publish business events for notifications, audit feeds and downstream integration.

**Why:** Decouples producers from consumers and supports replay within retention constraints.

**Trade-off:** Consumers must handle duplicates, ordering boundaries, schema evolution and eventual consistency.

## ADR-003: Transactional outbox for database-to-Kafka publication

**Decision:** Persist the business change and outbox record in one database transaction; publish asynchronously.

**Why:** Avoids the dual-write failure where the database commits but event publication fails (or vice versa).

**Trade-off:** Requires outbox cleanup, relay monitoring, duplicate handling and operational ownership.

## ADR-004: Redis is not a system of record

**Decision:** Use Redis only for rebuildable cache or explicitly ephemeral use cases.

**Why:** Financial correctness must rely on durable authoritative storage and transaction rules.

**Trade-off:** Cache invalidation and stale-read behavior must be designed and monitored.

## ADR-005: Isolate legacy Oracle integration

**Decision:** Use a Core Banking Adapter / anti-corruption layer.

**Why:** Prevents legacy schemas and protocols from leaking into domain services.

**Trade-off:** Adds an integration component and requires clear ownership of mapping, retries and reconciliation.

## ADR-006: Strong consistency for ledger, eventual consistency for side effects

**Decision:** Ledger postings are atomic and authoritative; notifications and projections are asynchronous.

**Why:** Preserves financial invariants while allowing scalable downstream processing.

**Trade-off:** User experience must communicate pending states and eventual updates.
