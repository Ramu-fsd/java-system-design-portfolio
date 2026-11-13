# Pattern Combination Guide

Common combinations:
- Strategy + Factory: select and construct a policy implementation.
- Decorator + Proxy: compose behavior while understanding interception semantics.
- Outbox + Idempotent Consumer: reliable publication with duplicate-safe processing.
- Saga + State Machine: explicit long-running workflow state and compensation.
- CQRS + Domain Events: separate read models updated from domain changes.
- Hexagonal + Adapter: ports define contracts; adapters connect infrastructure.

Combinations add complexity. Document ordering, ownership, failure handling and observability.
