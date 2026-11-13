# Solution Architect Review Checklist — Availability and Reliability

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
- Define an availability SLI from successful eligible requests, excluding documented client errors and planned maintenance only when the SLO policy permits.
- Set service-level objectives (SLOs) and error budgets; do not equate infrastructure uptime with end-to-end user availability.
- Use multi-AZ deployment, health checks, load balancing, graceful degradation, and dependency isolation where justified.
- Model correlated failures: shared database, identity provider, DNS, network, secrets manager, and deployment pipeline.
- Validate failover behavior with controlled game days and measure recovery, not merely instance replacement.
