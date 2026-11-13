# Architecture Decisions — Banking Microservices Platform

## ADR-001: Decompose by business capability

**Decision:** Services align to business capabilities and bounded contexts.

**Rationale:** Independent ownership and deployment are useful only when boundaries reflect cohesive business responsibilities.

**Trade-off:** Distributed workflows and operational complexity increase; service boundaries must be reviewed as the domain evolves.

## ADR-002: Service-owned data

**Decision:** Each service owns its persistence model and exposes data through APIs/events.

**Rationale:** Prevents hidden coupling and allows independent schema evolution.

**Trade-off:** Cross-service queries require APIs or projections and may be eventually consistent.

## ADR-003: Synchronous APIs plus asynchronous events

**Decision:** Use REST for immediate request/response needs and Kafka events for decoupled propagation.

**Rationale:** Avoids forcing all work into synchronous dependency chains.

**Trade-off:** Events introduce schema governance, duplicate handling, lag monitoring and replay concerns.

## ADR-004: Durable workflow state and idempotency

**Decision:** Critical commands use durable idempotency; long-running workflows persist state and deadlines.

**Rationale:** Networks fail and clients retry. A timeout cannot establish whether a remote operation committed.

**Trade-off:** Requires state machines, deduplication records, operational repair and reconciliation.

## ADR-005: Resilience and bounded resources

**Decision:** Explicit timeouts, bounded retries, bulkheads, concurrency caps and circuit breakers are applied selectively.

**Rationale:** Prevents local failures from cascading across the system.

**Trade-off:** More tuning and operational policy; fallback behavior must preserve business correctness.

## Domain-specific decision

Ledger is the financial system of record. Payment never writes ledger tables directly. Redis is not a balance authority. A transfer timeout is resolved by querying the original transfer/idempotency reference, not by creating a new transfer.

## Rejected alternatives

- Shared database with cross-service writes: rejected due to tight coupling and unclear ownership.
- Synchronous call chain for every workflow step: rejected due to cascading latency and availability coupling.
- Blind retry after timeout: rejected because it can duplicate business side effects.
- Splitting every entity into a separate service: rejected unless independent ownership, scaling or lifecycle justifies it.
