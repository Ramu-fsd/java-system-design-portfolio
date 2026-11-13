# Architecture Decision Records — Enterprise High Availability Architecture

## ADR-001: Recovery objectives are business-owned
**Decision:** Set RTO/RPO per business capability and data store with accountable owners.
**Rationale:** Criticality and acceptable data loss differ by process.
**Trade-offs:** Requires business impact analysis and recurring validation.

## ADR-002: Explicit data recovery strategy
**Decision:** Document replication, backup, restore, promotion and reconciliation separately.
**Rationale:** Replication can copy corruption or deletion and does not replace backup.
**Trade-offs:** More storage, operational complexity and testing effort.

## ADR-003: Controlled failover
**Decision:** Use health evidence, data-state checks and authorized incident command before promotion.
**Rationale:** Prevents split-brain and unverified data loss.
**Trade-offs:** Adds decision time; automate safe checks without removing accountability.

## ADR-004: Regular recovery exercises
**Decision:** Test restore, failover, failback and business continuity on a risk-based cadence.
**Rationale:** Runbooks and assumptions decay unless proven.
**Trade-offs:** Requires planned capacity, stakeholder time and safe test boundaries.
