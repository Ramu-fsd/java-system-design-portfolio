# Architecture Decision Records — API Gateway and Backend for Frontend

## ADR-001: Contract-first integration
**Decision:** Define and review API, event or file contracts before implementation.
**Rationale:** Makes ownership, compatibility and consumer impact explicit.
**Trade-offs:** Adds governance and coordination effort.

## ADR-002: Select sync or async per business need
**Decision:** Use request/response for immediate decisions and asynchronous integration for decoupling, burst absorption or independent processing.
**Rationale:** Aligns coupling and latency with business semantics.
**Trade-offs:** Async flows require eventual-consistency handling and operational replay.

## ADR-003: Idempotent retry and recovery
**Decision:** Define idempotency, retry bounds, quarantine and reconciliation as part of every critical integration.
**Rationale:** Network failures create uncertain outcomes and duplicate delivery.
**Trade-offs:** Requires durable keys, state tracking and runbooks.

## ADR-004: Central edge policy with domain ownership
**Decision:** Apply common edge controls at gateway/ingress while retaining business authorization and invariants in domain services.
**Rationale:** Balances consistency with service autonomy.
**Trade-offs:** Requires policy governance and clear responsibility boundaries.
