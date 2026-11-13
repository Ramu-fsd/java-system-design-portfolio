# Testing and quality strategy — Hospital bed and ICU management

## Test pyramid
- Unit tests: invariants, validation, lifecycle transitions and error paths.
- Repository tests: constraints, optimistic locking and transaction behavior.
- Integration tests: external gateways, messaging and persistence adapters.
- Contract tests: API schema and consumer/provider compatibility.
- Concurrency tests: duplicate requests, contested resources and retry behavior.
- End-to-end tests: representative user journeys.

## Minimum scenarios
1. Valid create and retrieve.
2. Invalid blank/null identifiers.
3. Unknown ID.
4. Valid lifecycle transition.
5. Illegal repeated transition.
6. Concurrent duplicate command.
7. Retry with the same idempotency key.
8. Persistence or downstream failure.

## Quality gates
Run `mvn clean verify`, static analysis, dependency vulnerability scanning and formatting checks in CI. Add test coverage thresholds only when they measure meaningful behavior; coverage percentage alone does not prove correctness.
