# System Design Case Study — Architecture Review Checklist

Use this checklist for each case study and for interview practice.

## Requirements and scope
- [ ] Users, actors, and critical business journeys are identified.
- [ ] Functional requirements and exclusions are explicit.
- [ ] Workload assumptions and growth expectations are stated.
- [ ] NFRs are measurable and have agreed definitions.
- [ ] Regulatory, privacy, audit, and security constraints are identified.

## Architecture and boundaries
- [ ] HLD shows clients, edge, services, messaging, data stores, and external systems.
- [ ] Service responsibilities and ownership are clear.
- [ ] Authoritative sources of truth are identified.
- [ ] Synchronous and asynchronous interactions have rationale.
- [ ] API contracts and event schemas are defined at a useful level.
- [ ] Data ownership and read-model boundaries are clear.

## Data and consistency
- [ ] Strong versus eventual consistency choices are explained.
- [ ] Transaction boundaries are explicit.
- [ ] Idempotency and duplicate handling are designed.
- [ ] Schema evolution and backward compatibility are addressed.
- [ ] Retention, archival, backup, and restore are considered.
- [ ] Reconciliation is defined where external systems or financial state are involved.

## Reliability and scale
- [ ] Timeouts, retries, backoff, circuit breakers, and bulkheads are considered.
- [ ] Partial failure and unknown outcomes are addressed.
- [ ] Capacity estimates include peak and failure headroom.
- [ ] Caching strategy and invalidation are explicit.
- [ ] Queue lag, backpressure, and replay are considered.
- [ ] Multi-AZ/region, RTO, and RPO are addressed where required.

## Security and operations
- [ ] Authentication and authorization are distinct and explicit.
- [ ] Sensitive data is protected in transit, at rest, and in telemetry.
- [ ] Secrets and workload identities are managed securely.
- [ ] Logs, metrics, traces, SLOs, and actionable alerts are defined.
- [ ] Deployment, rollback, runbooks, and ownership are addressed.
- [ ] Audit evidence and operational controls are included.

## Trade-offs and communication
- [ ] At least one alternative design is compared.
- [ ] Cost, complexity, latency, consistency, and operability trade-offs are explained.
- [ ] Assumptions are called out rather than hidden.
- [ ] The design is explained from business flow to technical detail.
- [ ] Failure scenarios are walked through end to end.

## Case study record

| Field | Value |
|---|---|
| Case study | |
| Reviewer / interviewer | |
| Date | |
| Strongest design decisions | |
| Open questions / assumptions | |
| Biggest risks | |
| Improvements for next iteration | |
