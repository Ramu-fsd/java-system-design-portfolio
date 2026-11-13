# Implementation Roadmap

The ZIP provides architecture case studies and documentation, not full runnable microservice source code. Build implementation repositories only after selecting a case study and agreeing its domain model.

## Suggested build order

1. Start with one bounded context and its API contract.
2. Implement a single service with unit, integration and contract tests.
3. Add persistence owned by that service.
4. Add authentication and service authorization.
5. Add an outbox and one event consumer.
6. Add idempotency and failure/retry behavior.
7. Add telemetry, health checks and dashboards.
8. Containerize and deploy to a local Kubernetes/OpenShift-compatible environment.
9. Add CI/CD, security scanning and deployment rollback.
10. Add load and failure tests before splitting further services.

Do not start by creating many empty Spring Boot applications. Prove the business boundary and end-to-end workflow first.
