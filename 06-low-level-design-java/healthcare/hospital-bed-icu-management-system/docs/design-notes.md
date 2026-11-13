# Design notes — Hospital bed and ICU management

## Core aggregate
`BedAllocation` is an immutable state snapshot. Its lifecycle is `REQUESTED → CONFIRMED`; illegal transitions are rejected.

## Main components
- `BedAllocation` — validated domain state.
- `HospitalBedManagementService` — use-case orchestration and in-memory repository boundary.
- `HospitalBedManagementApplication` — composition root / runnable demonstration.

## Design patterns and principles
- Repository-like abstraction is intentionally kept in the service for this small exercise; extract an interface when persistence or multiple implementations are introduced.
- State transition logic is centralized rather than spread across callers.
- Dependency injection is used for `Clock`.
- Immutability reduces accidental shared-state mutation.

## Concurrency and persistence
`ConcurrentHashMap.compute` makes each per-key update atomic within this process. It does not provide distributed locking or database transaction guarantees. A production implementation should use a version column / optimistic locking or an explicit transaction with suitable isolation.

## Interview discussion
1. Which invariants belong in the aggregate?
2. What happens if two callers progress the same request concurrently?
3. How would you make the operation idempotent?
4. What repository and transaction boundaries would you introduce?
5. Which metrics, logs and audit events are required?
