# Pattern Combination Guide

| Combination | Why it is used | Watch-outs |
|---|---|---|
| API Gateway + BFF | Central edge policy plus channel-specific aggregation | Avoid duplicating business logic in BFFs |
| Saga + Outbox + Idempotent Consumer | Reliable multi-service workflow publication and processing | Define compensation, deduplication and reconciliation |
| CQRS + Event-Driven Projections | Separate write model from query-optimized views | Eventual consistency and replay complexity |
| Circuit Breaker + Timeout + Bulkhead | Bound dependency failures and isolate resources | Retry storms and misleading fallbacks |
| Cache-Aside + Read Replica | Reduce read pressure | Staleness, invalidation and replica lag |
| OAuth/OIDC + mTLS | User identity plus workload identity | Distinguish user tokens from service certificates |
| Strangler Fig + Anti-Corruption Layer | Incremental legacy modernization | Routing ownership and data consistency |
