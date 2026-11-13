# Solution Architect Review Checklist — Disaster Recovery and Business Continuity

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
- Define RTO and RPO per business capability and data set, approved by business and risk owners.
- Distinguish backup restore, pilot light, warm standby, and active-active strategies.
- Document regional dependencies, replication mode, DNS/network failover, secrets, identity, and external connectivity.
- Test restore and regional recovery end to end; record achieved RTO/RPO and data-loss behavior.
- Define failback, reconciliation, customer communication, and decision authority.
