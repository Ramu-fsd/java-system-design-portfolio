# Resilience and Fault Tolerance

An application and platform resilience architecture using timeout budgets, bounded retries, circuit breakers, bulkheads, load shedding, graceful degradation and fault-injection testing.

## Included assets
- `diagrams/high-level-ha-dr-architecture.drawio` — editable topology and recovery boundary view.
- `diagrams/failover-and-recovery-flow.drawio` — editable failure/recovery flow.
- `mermaid/high-level-ha-dr-architecture.mmd` — text-based architecture.
- `mermaid/failover-or-recovery-sequence.mmd` — sequence view.
- `documentation/` — overview, RTO/RPO, resilience, security, operations, testing and ADRs.

## Architecture summary
Requests flow through edge, gateway and services with propagated deadlines. Each dependency call has bounded timeouts and retry rules. Circuit breakers stop repeated calls to unhealthy dependencies; bulkheads isolate resource pools. Services degrade noncritical features and shed load before exhausting shared resources. Telemetry and recovery tests validate behavior.

## Key principle
Retries can amplify an outage. Use bounded exponential backoff with jitter, retry only safe/transient operations, and make commands idempotent.
