# Maintainability and Deployability

## Purpose
Keep systems changeable, testable, supportable, and safely deployable over their expected lifetime.

## Key architecture considerations
- Define modularity, API/event compatibility, coding standards, dependency policy, and ownership.
- Automate build, test, security scanning, artifact promotion, and deployment with traceable approvals.
- Use backward-compatible database and event-schema migrations; support rolling deployment overlap.
- Define rollback or roll-forward strategy, feature flags, canary/blue-green criteria, and verification.
- Track technical debt, operational toil, support documentation, and recovery knowledge.

## Real-world example
For a Spring Boot service on OpenShift/ROSA, use readiness/liveness probes appropriately, resource requests/limits, rolling deployment controls, and externalized secrets/configuration.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
