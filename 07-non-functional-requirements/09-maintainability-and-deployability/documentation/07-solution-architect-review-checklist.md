# Solution Architect Review Checklist — Maintainability and Deployability

- [ ] Business journey and criticality documented.
- [ ] NFR statements measurable and testable.
- [ ] Workload, data volume, peak, burst, and growth assumptions recorded.
- [ ] Measurement boundary and dependency map clear.
- [ ] Failure modes and degraded behavior documented.
- [ ] Security, privacy, audit, and data correctness reviewed.
- [ ] Recovery paths and operational ownership defined.
- [ ] Test evidence demonstrates agreed targets.
- [ ] Residual risks and exceptions have named approvers.

## Topic prompts
- Define modularity, API/event compatibility, coding standards, dependency policy, and ownership.
- Automate build, test, security scanning, artifact promotion, and deployment with traceable approvals.
- Use backward-compatible database and event-schema migrations; support rolling deployment overlap.
- Define rollback or roll-forward strategy, feature flags, canary/blue-green criteria, and verification.
- Track technical debt, operational toil, support documentation, and recovery knowledge.
