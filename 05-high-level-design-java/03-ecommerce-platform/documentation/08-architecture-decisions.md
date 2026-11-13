# Architecture Decision Records — E-commerce Platform

## ADR-001: Data ownership and source of truth
**Decision:** Use read-optimized catalog/search; authoritative inventory reservations; saga orchestration for checkout; cache-aside for catalog with explicit invalidation and bounded staleness.

**Alternatives:** shared writable database, synchronous-only orchestration, event-only state, or a single deployable application.

**Consequences:** explicit ownership improves integrity and change isolation but requires API/event governance, operational maturity and reconciliation.

## ADR-002: Synchronous versus asynchronous work
Keep user-facing validation and durable acceptance synchronous. Move independent notifications, projections and long-running work to asynchronous processing with idempotent consumers.

## ADR-003: Deployment topology
Use multi-AZ for availability within a region. Use multi-region DR only when business RTO/RPO justifies replication, failover and consistency complexity.
