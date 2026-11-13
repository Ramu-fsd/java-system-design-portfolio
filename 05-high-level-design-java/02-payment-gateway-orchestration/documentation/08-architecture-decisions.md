# Architecture Decision Records — Payment Gateway Orchestration

## ADR-001: Data ownership and source of truth
**Decision:** Separate payment intent from attempts; use processor adapters and routing policies; store tokens rather than raw card data; treat timeouts as unknown outcomes requiring inquiry/reconciliation, not automatic blind resubmission.

**Alternatives:** shared writable database, synchronous-only orchestration, event-only state, or a single deployable application.

**Consequences:** explicit ownership improves integrity and change isolation but requires API/event governance, operational maturity and reconciliation.

## ADR-002: Synchronous versus asynchronous work
Keep user-facing validation and durable acceptance synchronous. Move independent notifications, projections and long-running work to asynchronous processing with idempotent consumers.

## ADR-003: Deployment topology
Use multi-AZ for availability within a region. Use multi-region DR only when business RTO/RPO justifies replication, failover and consistency complexity.
