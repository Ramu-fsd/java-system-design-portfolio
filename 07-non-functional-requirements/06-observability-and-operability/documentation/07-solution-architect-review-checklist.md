# Solution Architect Review Checklist — Observability and Operability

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
- Define SLIs and SLOs for critical journeys and publish service dashboards.
- Use structured logs with correlation/trace IDs; exclude secrets, credentials, and unnecessary personal data.
- Instrument distributed traces across synchronous calls and asynchronous message processing.
- Create actionable alerts based on user impact, SLO burn rate, and actionable symptoms.
- Document runbooks, ownership, escalation, deployment rollback, and incident communication.
