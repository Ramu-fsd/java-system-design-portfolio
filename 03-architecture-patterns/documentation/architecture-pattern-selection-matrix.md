# Pattern Selection Matrix

| Requirement / problem | Candidate patterns | Key decision |
|---|---|---|
| Independent service deployment | Database per Service, bounded contexts | Is independent ownership worth distributed complexity? |
| Cross-service business process | Saga, Outbox, idempotent consumer | What are compensation and reconciliation rules? |
| Slow/unreliable dependency | Timeout, Circuit Breaker, Bulkhead | What is a safe degraded outcome? |
| High-volume read workload | Cache-Aside, CQRS, read replicas | How stale may data be? |
| Legacy modernization | Strangler Fig, Adapter, ACL | How are traffic and data ownership migrated? |
| Channel-specific API needs | BFF, API Composition | Is aggregation genuinely channel-specific? |
| Audit/history reconstruction | Event Sourcing (selectively) | Are replay and event schema costs justified? |
