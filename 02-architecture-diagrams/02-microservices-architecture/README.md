# 02 — Microservices Architecture

A portfolio-grade collection of five illustrative microservices architecture case studies. The category emphasizes service boundaries, domain ownership, API/event contracts, distributed transactions, resilience, security, observability, deployment and NFR trade-offs.

## Case studies

| # | Project | Primary learning outcomes |
|---:|---|---|
| 01 | Banking Microservices Platform | Account/payment/ledger boundaries, transfer correctness, outbox, idempotency, audit |
| 02 | E-commerce Microservices Platform | Product/catalog, cart, order, inventory, payment, fulfillment, Saga |
| 03 | Order Management Platform | Order state machine, orchestration vs choreography, compensation, workflow recovery |
| 04 | Insurance Platform | Policy, underwriting, claims, documents, partner integration, long-running workflows |
| 05 | Travel Booking Platform | Search, availability, reservation holds, booking, payment, expiry and compensation |

## Common technology baseline

- Java 21 and Spring Boot
- REST/JSON for synchronous APIs; Kafka/Confluent for asynchronous events
- PostgreSQL as an illustrative service-owned relational store; Redis for cache/short-lived coordination where justified
- API Gateway / ingress; OAuth2/OIDC and JWT; service authorization; mTLS for service-to-service where appropriate
- OpenShift on AWS (ROSA) as the container platform reference; Kubernetes concepts are portable
- Jenkins/Bitbucket/Maven or equivalent CI/CD
- Micrometer, OpenTelemetry and Splunk-compatible centralized logging

Technology is illustrative. Select the actual database, messaging platform, gateway, deployment platform and identity provider based on enterprise standards and workload evidence.

## Standard project contents

Each case study includes:
- `README.md`
- `diagrams/high-level-architecture.drawio`
- `diagrams/component-architecture.drawio`
- `mermaid/high-level-architecture.mmd`
- `documentation/architecture-overview.md`
- `documentation/service-boundaries-and-data-ownership.md`
- `documentation/api-and-event-contracts.md`
- `documentation/architecture-decisions.md`
- `documentation/nfr-security-and-operations.md`

## Recommended learning order

1. Read the project README and business context.
2. Review the high-level and component diagrams.
3. Identify service boundaries and data ownership.
4. Walk through the critical business workflow.
5. Review synchronous and asynchronous contracts.
6. Challenge the ADRs and NFR assumptions.
7. Explain failure handling, security, observability and deployment.

## Important design principles

1. Split services around business capabilities and bounded contexts, not technical layers.
2. Each service owns its data; avoid shared tables and cross-service database writes.
3. Use synchronous calls only when the caller needs an immediate answer.
4. Use events for decoupled state propagation and asynchronous workflows.
5. Assume network calls fail, time out, duplicate and arrive late.
6. Use durable idempotency and explicit state machines for critical workflows.
7. Use Saga/compensation for distributed workflows; do not pretend there is one ACID transaction across services.
8. Apply an outbox/inbox or equivalent reliable messaging design where required.
9. Scale services independently but protect databases and downstream dependencies with concurrency limits.
10. Keep operational ownership, observability and recovery design part of the architecture.

## Scope and caveats

These are architecture case studies, not complete runnable applications or production deployment blueprints. Numerical targets are examples only. A real implementation needs detailed domain discovery, threat modelling, data classification, workload modelling, load testing, failure testing, operational sign-off and architecture governance.
