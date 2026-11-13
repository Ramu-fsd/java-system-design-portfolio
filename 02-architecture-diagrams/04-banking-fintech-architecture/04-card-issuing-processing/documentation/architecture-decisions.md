# Card Issuing & Processing — Architecture Decision Records

## ADR-001: Domain-aligned service ownership
**Status:** Proposed

**Decision:** Align service boundaries to business capabilities and data ownership.

**Rationale:** Limits coupling and clarifies accountability.

**Trade-offs:** Requires API/event contracts and distributed workflow management.

## ADR-002: Preserve authoritative financial ownership
**Status:** Proposed

**Decision:** Financial postings and balances are controlled by the designated ledger/core system, not duplicated as independently writable balances across services.

**Rationale:** Protects financial invariants and reconciliation.

**Trade-offs:** Core integration latency and availability become explicit architectural dependencies.

## ADR-003: Combine synchronous decisions with asynchronous propagation
**Status:** Proposed

**Decision:** Use synchronous calls for immediate decisions and durable events for downstream workflows and projections.

**Rationale:** Balances response needs with decoupling.

**Trade-offs:** Eventual consistency and operational complexity.

## ADR-004: Design for retries and ambiguous outcomes
**Status:** Proposed

**Decision:** Require idempotency, queryable transaction state, bounded retries and reconciliation.

**Rationale:** Client and network failures can occur after a downstream financial action succeeds.

**Trade-offs:** Additional durable state and recovery procedures.

## Context-specific decision
Authorization decisions have strict latency and availability needs. Distinguish authorization holds from clearing and final ledger postings. Protect PAN and sensitive authentication data according to applicable card-data standards.
