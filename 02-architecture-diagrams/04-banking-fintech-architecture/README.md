# Banking & Fintech Architecture Portfolio

Architect-level reference designs for regulated financial services. The case studies focus on business capabilities, trust boundaries, authoritative data, financial correctness, integration, security, resilience, and operational controls.

## Case studies
1. [Digital Banking Platform](01-digital-banking-platform/README.md) — customer channels, account services, payments, ledger, identity and fraud.
2. [Payment Gateway & Orchestration](02-payment-gateway-orchestration/README.md) — merchant integration, routing, authorization, capture, settlement and reconciliation.
3. [Digital Lending Platform](03-digital-lending-platform/README.md) — application intake, KYC, underwriting, decisioning, disbursement and repayment.
4. [Card Issuing & Processing](04-card-issuing-processing/README.md) — card lifecycle, authorization, limits, clearing, settlement and disputes.
5. [Wealth & Investment Platform](05-wealth-investment-platform/README.md) — portfolio, orders, suitability, market data, custody and reporting.

## Cross-cutting architecture themes
- Domain-driven boundaries and clear system-of-record ownership.
- API security, customer identity, workload identity, mTLS and least privilege.
- Ledger integrity, idempotency, immutable financial records and reconciliation.
- Synchronous APIs for immediate decisions; events for durable asynchronous workflows.
- Strong consistency where financial invariants require it; eventual consistency for projections and notifications.
- Multi-AZ resilience, tested disaster recovery, observability, capacity management and controlled deployments.

## Technology mapping (illustrative)
Java 21, Spring Boot, Kafka / Confluent, PostgreSQL / Oracle, Redis, AWS services, OpenShift on AWS (ROSA), Jenkins, Vault, internal PKI, Splunk and distributed tracing. Select actual services and controls based on enterprise standards and regulatory obligations.

## Portfolio use
Each case study contains editable Draw.io diagrams, Mermaid source, architecture overview, domain/data boundaries, integration contracts, security/NFR/operations, and ADRs. Use the documents to explain trade-offs rather than presenting the designs as universal templates.

**Scope:** Reference architecture documentation only. These are not runnable applications, certified compliance implementations, or production deployment manifests. NFR targets and regulatory controls require validation by business, risk, security, legal, platform and operations teams.
