# Trading and Market Data Events — Architecture Decision Records

## ADR-001: Use asynchronous domain events for decoupled reactions
**Status:** Proposed

**Decision:** Publish domain facts to a durable event platform and let independent consumer groups react.

**Rationale:** Reduces synchronous coupling and supports replay, fan-out, and independent scaling.

**Trade-offs:** Eventual consistency, more operational complexity, schema governance, and harder end-to-end debugging.

## ADR-002: Use an outbox for reliable publication
**Status:** Proposed

**Decision:** Persist business state and an outbox record in one local transaction, then publish asynchronously.

**Rationale:** Avoids the unsafe dual-write between a database and broker.

**Trade-offs:** Additional relay/CDC operations and outbox lifecycle management.

## ADR-003: Assume at-least-once delivery
**Status:** Proposed

**Decision:** Build idempotent consumers and durable deduplication.

**Rationale:** Handles retries and crash windows without relying on broad exactly-once claims.

**Trade-offs:** Consumer state and event identity must be designed carefully.

## ADR-004: Partition by business aggregate
**Status:** Proposed

**Decision:** Start with `instrumentId (or instrumentId + venue)` where ordering within an aggregate is required.

**Rationale:** Preserves local ordering for the business entity.

**Trade-offs:** Hot-key risk and partition-count planning constraints.
