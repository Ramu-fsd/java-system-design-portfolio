# Solution Architect Discussion Guide

Use this guide to explain the case study in architecture reviews and senior engineering interviews. Adapt the design to the question; do not present illustrative assumptions as facts about a real production bank.

## 1. Start with business context

Explain the platform's core journeys:
- Customer authentication and account access.
- Account summary and transaction history.
- Fund transfer initiation, validation and posting.
- Ledger updates and downstream event publication.
- Notifications and operational reporting.

Clarify transaction criticality, expected volumes, customer channels, regulatory constraints and availability expectations before selecting technologies.

## 2. Explain the end-to-end fund transfer

A strong walkthrough should cover:
1. Client submits a transfer with a durable idempotency key.
2. Gateway authenticates the request and applies edge controls.
3. Payment service validates business rules and authorization.
4. Ledger service performs the required atomic financial posting.
5. The database transaction writes ledger entries and an outbox record atomically.
6. An outbox relay publishes the event to Kafka.
7. Consumers process at least once and enforce idempotency.
8. Client receives a durable state; status can be queried using the original transfer reference.

Discuss the ambiguous timeout case: the ledger may have committed even if the client did not receive the response. Never create a new transfer with a new key just because the response timed out.

## 3. Defend major technology decisions

Be ready to explain:
- Why services are separated by business capability and data ownership.
- Why Kafka is used for asynchronous event distribution.
- Why Redis is a cache and not a financial source of truth.
- Why a transactional outbox is needed.
- Why Java 21 virtual threads do not remove database or downstream concurrency limits.
- Why HPA requires database, Kafka and node-capacity guardrails.
- Why service-level authorization remains necessary after gateway JWT validation.
- Why multi-AZ and multi-region DR solve different failure scenarios.

## 4. Non-functional requirements

For each critical journey, define:
- Traffic and peak workload model.
- p50/p95/p99 latency.
- Success/error rate and availability.
- Data consistency and durability.
- Security and audit requirements.
- Capacity headroom and scale-out time.
- RTO/RPO and recovery dependencies.

Explain how targets are validated through baseline, peak, stress, spike, soak, dependency-failure and DR tests.

## 5. Production operations

Describe how you would:
- Trace a customer request using trace and correlation identifiers.
- Use structured logs, metrics and distributed traces.
- Diagnose JVM GC, CPU throttling, pool wait, slow queries and Kafka lag.
- Define SLOs and error budgets.
- Lead an incident, mitigate impact, communicate and run a blameless RCA.
- Verify financial reconciliation after a recovery or replay.

## 6. Security discussion

Cover:
- OIDC/OAuth2 authorization code flow with PKCE for public clients.
- JWT validation and service-level authorization.
- Workload identity and service-to-service mTLS where appropriate.
- Internal PKI and certificate rotation.
- Vault/KMS-backed secret management.
- Kafka TLS/ACLs, database least privilege and audit controls.
- Sensitive-data masking in logs and telemetry.

Clarify that browser-facing HTTPS is normally server-authenticated TLS; client-certificate mTLS is only appropriate where client certificate provisioning and lifecycle are explicitly designed.

## 7. Disaster recovery discussion

Explain the difference between:
- Multi-AZ high availability.
- Backup and restore.
- Pilot light.
- Warm standby.
- Active-active.

State that RTO/RPO come from business impact analysis. Regional failover requires primary fencing, recovery-point assessment, dependency restoration, financial reconciliation and authorized traffic switching. Failback is a separate controlled operation.

## 8. Common challenge questions

1. What happens if Kafka is unavailable after a ledger commit?
2. How do you prevent duplicate debit on client retries?
3. What if HPA creates more pods than the database can support?
4. How do you avoid hot Kafka partitions?
5. How do you scale consumers without causing harmful rebalances?
6. What happens if Redis becomes unavailable?
7. How do you know whether a timed-out transfer committed?
8. How do you handle a database failover during active transactions?
9. How do you recover Kafka offsets and events in another region?
10. How do you prove a DR exercise meets RTO/RPO?
11. How do you prevent sensitive data leaking into Splunk?
12. How do you choose between synchronous and asynchronous service calls?

## 9. Interview answer structure

Use this sequence:
1. Clarify requirements and constraints.
2. State assumptions explicitly.
3. Present the high-level design.
4. Explain service boundaries and data ownership.
5. Walk through the critical transaction.
6. Cover security and failure handling.
7. Quantify NFRs and capacity assumptions.
8. Explain observability and operations.
9. Discuss trade-offs and alternatives.
10. State risks, validation plan and open decisions.
