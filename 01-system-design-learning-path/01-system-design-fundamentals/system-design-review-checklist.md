# System Design Review Checklist — Fundamentals

Use this checklist during design reviews and interview practice.

## Problem framing
- [ ] Business objective and success measures are explicit.
- [ ] Primary users, actors, and external systems are identified.
- [ ] In-scope and out-of-scope capabilities are documented.
- [ ] Critical business journeys and failure consequences are understood.
- [ ] Assumptions and unknowns are visible.

## Requirements and workload
- [ ] Functional requirements are testable.
- [ ] NFRs have measurable targets and owners.
- [ ] Average and peak traffic are estimated.
- [ ] Read/write mix and burst patterns are understood.
- [ ] Payload sizes, data growth, retention, and archival are estimated.
- [ ] Geographic distribution and data residency are considered.

## Architecture and data
- [ ] Service boundaries align with business capabilities.
- [ ] System-of-record ownership is explicit.
- [ ] API contracts and event contracts are identified.
- [ ] Consistency requirements are defined per workflow.
- [ ] Idempotency and duplicate delivery are addressed.
- [ ] Cache correctness and invalidation are addressed.
- [ ] Synchronous and asynchronous interactions are justified.

## Reliability and security
- [ ] Timeouts, retries, circuit breakers, and bulkheads are considered.
- [ ] Dependency failures and degraded modes are documented.
- [ ] Availability, RTO, and RPO targets are testable.
- [ ] Authentication, authorization, and service identity are defined.
- [ ] Encryption, secrets, audit, and sensitive-data handling are covered.
- [ ] Threat boundaries and abuse cases are reviewed.

## Operability and communication
- [ ] Logs, metrics, traces, dashboards, and alerts are planned.
- [ ] Capacity, autoscaling, and load testing are planned.
- [ ] Deployment and rollback strategy are documented.
- [ ] Backup, restore, and DR tests are planned.
- [ ] Cost and operational complexity are discussed.
- [ ] Key trade-offs, risks, and open decisions are recorded.
