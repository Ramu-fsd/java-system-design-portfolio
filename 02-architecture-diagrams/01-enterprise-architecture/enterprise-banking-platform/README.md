# Enterprise Banking Platform — Architecture Case Study

> A portfolio-grade, illustrative enterprise banking architecture case study demonstrating solution architecture, distributed systems design, cloud deployment, security, data management, non-functional requirements, observability and disaster recovery.

## 1. Overview

This repository presents an end-to-end reference architecture for a digital banking platform supporting customer and account journeys, fund transfers, ledger posting, transaction history and asynchronous notifications.

It is designed as an architecture learning and portfolio project. It is **not** a production deployment blueprint, and all capacity, latency, availability and recovery targets must be validated against real business requirements and workload evidence.

## 2. Architecture at a glance

### Core technology context

| Layer | Reference technologies |
|---|---|
| Frontend / edge | React, Amazon S3, CloudFront, AWS WAF |
| API entry | Route 53 / enterprise DNS, ALB, API Gateway |
| Application | Java 21, Spring Boot, microservices |
| Container platform | OpenShift on AWS (ROSA) |
| Messaging | Apache Kafka / Confluent |
| Cache | Redis |
| Data | PostgreSQL, Oracle; analytical platform where required |
| Security | OIDC / PingFederate, JWT, mTLS where appropriate, internal PKI, Vault, KMS |
| Delivery | Jenkins, Bitbucket, Maven, Terraform / infrastructure as code |
| Observability | Micrometer, OpenTelemetry, Splunk |
| Operations | HPA, SLI/SLO, incident management, DR runbooks |

Technology choices are illustrative and should be adapted to enterprise standards and platform capabilities.

## 3. Architecture diagrams

Editable diagrams are in `diagrams/`; Mermaid source is in `mermaid/`.

| Architecture area | Draw.io diagram | Mermaid source |
|---|---|---|
| High-level architecture | [high-level-architecture.drawio](diagrams/high-level-architecture.drawio) | [high-level-architecture.mmd](mermaid/high-level-architecture.mmd) |
| Component architecture | [component-architecture.drawio](diagrams/component-architecture.drawio) | [component-architecture.mmd](mermaid/component-architecture.mmd) |
| Fund transfer sequence | [fund-transfer-sequence.drawio](diagrams/fund-transfer-sequence.drawio) | [fund-transfer-sequence.mmd](mermaid/fund-transfer-sequence.mmd) |
| Deployment architecture | [deployment-architecture.drawio](diagrams/deployment-architecture.drawio) | [deployment-architecture.mmd](mermaid/deployment-architecture.mmd) |
| Security architecture | [security-architecture.drawio](diagrams/security-architecture.drawio) | [security-architecture.mmd](mermaid/security-architecture.mmd) |
| Data architecture | [data-architecture.drawio](diagrams/data-architecture.drawio) | [data-architecture.mmd](mermaid/data-architecture.mmd) |
| NFR architecture | [nfr-architecture.drawio](diagrams/nfr-architecture.drawio) | [nfr-architecture.mmd](mermaid/nfr-architecture.mmd) |
| Observability & operations | [observability-operations.drawio](diagrams/observability-operations.drawio) | [observability-operations.mmd](mermaid/observability-operations.mmd) |
| Resilience & disaster recovery | [resilience-disaster-recovery.drawio](diagrams/resilience-disaster-recovery.drawio) | [resilience-disaster-recovery.mmd](mermaid/resilience-disaster-recovery.mmd) |

Open `.drawio` files with [diagrams.net](https://app.diagrams.net/). Mermaid files can be rendered by GitHub or a Mermaid-compatible editor.

## 4. Documentation map

### Business and solution foundation
- [Business requirements](documentation/business-requirements.md)
- [Functional requirements](documentation/functional-requirements.md)
- [Technology stack](documentation/technology-stack.md)
- [Architecture decisions](documentation/architecture-decisions.md)

### Application and integration design
- [Fund transfer workflow and failure handling](documentation/fund-transfer-workflow-and-failure-handling.md)
- [Deployment architecture](documentation/deployment-architecture.md)
- [Deployment architecture decisions](documentation/deployment-architecture-decisions.md)

### Security and data
- [Security architecture](documentation/security-architecture.md)
- [Security control matrix](documentation/security-control-matrix.md)
- [Security architecture decisions](documentation/security-architecture-decisions.md)
- [Data architecture](documentation/data-architecture.md)
- [Ledger data model](documentation/ledger-data-model.md)
- [Data architecture decisions](documentation/data-architecture-decisions.md)

### Quality attributes and operations
- [Non-functional requirements](documentation/non-functional-requirements.md)
- [NFR architecture](documentation/nfr-architecture.md)
- [NFR targets and validation](documentation/nfr-targets-and-validation.md)
- [Performance and capacity planning](documentation/performance-and-capacity-planning.md)
- [Observability architecture](documentation/observability-architecture.md)
- [SLIs, SLOs and error budgets](documentation/sli-slo-error-budget.md)
- [Incident management and RCA](documentation/incident-management-and-rCA.md)
- [Operations and deployment](documentation/operations-and-deployment.md)
- [Resilience and disaster recovery](documentation/resilience-disaster-recovery.md)
- [Resilience patterns and timeouts](documentation/resilience-patterns-and-timeouts.md)
- [DR runbook and test plan](documentation/dr-runbook-and-test-plan.md)

For the complete topic inventory, see [Architecture Catalogue](documentation/architecture-catalogue.md). For interview preparation, see [Solution Architect Discussion Guide](documentation/solution-architect-discussion-guide.md).

## 5. Critical architecture principles

1. **Ledger correctness first:** debit and credit effects must be atomic within the authoritative ledger boundary.
2. **Immutable financial history:** correct errors through compensating entries; do not mutate posted ledger history.
3. **Idempotency:** use durable idempotency keys and database constraints to prevent duplicate financial effects.
4. **Outbox pattern:** use a transactional outbox to bridge database commits and Kafka publication; consumers must tolerate duplicates.
5. **Explicit data ownership:** each domain has a clear system of record. Avoid competing authoritative ledgers.
6. **Cache is not truth:** Redis is an optimization, not the financial system of record.
7. **Authorization at services:** gateway token validation does not replace service-level business authorization.
8. **Bounded resources:** HPA scale-out must respect database connection budgets, Kafka partition limits and downstream capacity.
9. **Timeouts are ambiguous:** a client timeout does not prove a transfer failed. Query the original transfer reference and idempotency key.
10. **DR requires proof:** multi-AZ is not multi-region DR; recovery must include fencing, data validation and financial reconciliation.

## 6. Important assumptions and validation

- PostgreSQL and Oracle placements are reference examples. A real institution must explicitly identify the authoritative ledger and account systems.
- API Gateway integration patterns depend on API type and supported private connectivity configuration.
- Public browser access normally uses server-authenticated HTTPS; client-certificate mTLS is a separate managed-client design decision.
- Kafka delivery across database boundaries is not magically end-to-end exactly once.
- Numerical TPS, latency, availability, RTO and RPO values are illustrative until approved and load-tested.
- ROSA, AWS networking, database HA and Kafka DR capabilities must be validated against the selected service versions and enterprise standards.

## 7. Suggested repository structure

```text
enterprise-banking-platform/
├── README.md
├── .gitignore
├── diagrams/
├── documentation/
├── images/
└── mermaid/
```

## 8. How to explore this project

Recommended reading sequence:
1. High-level and component architecture.
2. Fund transfer sequence and failure handling.
3. Deployment and security architecture.
4. Data architecture and ledger model.
5. NFR and capacity planning.
6. Observability and incident management.
7. Resilience and disaster recovery.

## 9. Disclaimer

This case study is an educational architecture reference created for portfolio and interview discussion. It does not represent the internal architecture of any specific bank or financial institution. Production adoption requires detailed requirements, threat modelling, data governance, compliance review, capacity testing, operational readiness and formal architecture approval.
