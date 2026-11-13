# Architecture Decision Records — Progressive Delivery: Blue-Green and Canary

## ADR-001: Immutable artifact promotion
**Decision:** Build once and promote the same artifact digest across environments.
**Rationale:** Reduces environment drift and makes releases traceable.
**Trade-offs:** Runtime configuration and secrets must be managed separately.

## ADR-002: Declarative deployment state
**Decision:** Store desired deployment configuration in version control and use an approved reconciler or controlled pipeline.
**Rationale:** Provides reviewable, repeatable changes and drift visibility.
**Trade-offs:** Requires repository governance and controller/platform operations.

## ADR-003: Automated health gates
**Decision:** Gate traffic expansion or release completion on technical and business health signals.
**Rationale:** Detects regressions before full exposure.
**Trade-offs:** Requires reliable telemetry, thresholds and bake time.

## ADR-004: Controlled infrastructure state
**Decision:** Use protected remote Terraform state with encryption, access control, locking and versioning.
**Rationale:** Protects sensitive state and prevents concurrent conflicting operations.
**Trade-offs:** Backend availability and recovery become operational dependencies.
