# Architecture decisions and trade-offs — Hospital bed and ICU management

## ADR-001: Immutable domain snapshots
**Decision:** Represent the current domain state using a Java record and replace the snapshot on transitions.

**Rationale:** Clear invariants, safe sharing and simple tests.

**Trade-off:** A record is not a complete aggregate by itself; richer domain behavior may justify a class with encapsulated methods.

## ADR-002: In-memory concurrent store for the exercise
**Decision:** Use a concurrent map in the learning implementation.

**Rationale:** Keeps focus on object collaboration and lifecycle behavior without infrastructure setup.

**Trade-off:** Data is volatile and local to one JVM. Production must use durable storage and database-enforced consistency.

## ADR-003: Service-layer orchestration
**Decision:** Centralize use-case operations in a service.

**Rationale:** Prevents callers from bypassing lifecycle checks.

**Trade-off:** Extract repository and domain-policy interfaces as complexity grows.

## Alternatives to discuss
- Optimistic vs pessimistic locking.
- Synchronous API vs asynchronous command/event.
- Relational database vs specialized store.
- Single service vs bounded-context separation.
