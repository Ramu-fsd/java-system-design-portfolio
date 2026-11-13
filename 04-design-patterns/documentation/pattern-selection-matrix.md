# Pattern Selection Matrix

| Problem | Candidate pattern | Validate |
|---|---|---|
| Construction varies by provider | Factory | Is construction genuinely variable? |
| Add behavior without subclass explosion | Decorator | Is ordering and composition clear? |
| Select algorithm by policy | Strategy | Are policies independently testable? |
| Translate legacy contract | Adapter | Is the translation boundary explicit? |
| Reliable DB-to-event publication | Transactional Outbox / CDC | Is duplicate delivery handled? |
| Long-running multi-service workflow | Saga | Are compensation and reconciliation defined? |
| Separate read/write workloads | CQRS | Does the complexity justify separate models? |
| Protect domain invariants | Aggregate | Is the boundary small and consistent? |
| Isolate domain from infrastructure | Hexagonal | Are dependencies pointing inward? |
