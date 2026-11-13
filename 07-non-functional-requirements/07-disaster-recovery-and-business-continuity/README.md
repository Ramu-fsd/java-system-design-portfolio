# Disaster Recovery and Business Continuity

## Purpose
Recover critical services and data within business-approved recovery objectives after a major disruption.

## Key architecture considerations
- Define RTO and RPO per business capability and data set, approved by business and risk owners.
- Distinguish backup restore, pilot light, warm standby, and active-active strategies.
- Document regional dependencies, replication mode, DNS/network failover, secrets, identity, and external connectivity.
- Test restore and regional recovery end to end; record achieved RTO/RPO and data-loss behavior.
- Define failback, reconciliation, customer communication, and decision authority.

## Real-world example
For a ledger, a low RPO requirement may require synchronous or carefully designed replication and explicit handling of in-flight transactions. Validate latency and consistency trade-offs.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
