# Architecture Catalogue

This catalogue maps the nine architecture areas in the Enterprise Banking Platform case study to their main artifacts and design questions.

| # | Area | Primary artifacts | Main design questions |
|---:|---|---|---|
| 1 | High-level architecture | HLD diagram, business/functional requirements | What are the business capabilities, trust boundaries and major integrations? |
| 2 | Component architecture | Component diagram | Which service owns each capability and how are components coupled? |
| 3 | Fund transfer workflow | Sequence and failure diagrams, workflow document | How are idempotency, ledger atomicity, timeouts, retries and events handled? |
| 4 | Deployment architecture | Deployment diagram and decisions | How do DNS, WAF, CDN, ALB, API Gateway, ROSA and CI/CD fit together? |
| 5 | Security architecture | Security diagram, control matrix, decisions | How are identity, service authorization, mTLS, secrets, PKI and audit addressed? |
| 6 | Data architecture | Data diagram, ledger model, decisions | What is the system of record, how is data owned, and how are consistency and events managed? |
| 7 | NFR architecture | NFR diagram, capacity planning, validation register | What throughput, latency, availability, scalability and recovery objectives are required? |
| 8 | Observability & operations | Observability diagram, SLO guide, incident lifecycle | How are customer journeys measured, diagnosed, alerted and operated? |
| 9 | Resilience & DR | DR diagram, failover workflow, runbook | How does the platform survive AZ/region failures and prove recovery correctness? |

## Cross-cutting architecture decisions

- Domain ownership and service boundaries.
- Synchronous versus asynchronous integration.
- API contracts and event schema evolution.
- Authentication, authorization and trust boundaries.
- Data classification, retention and encryption.
- Availability zones, regions and failure domains.
- Capacity budgets and backpressure.
- Deployment, rollback and configuration management.
- Observability, incident response and operational ownership.
- Architecture governance and evidence-based validation.

## Review status

The folder tree confirms the expected diagrams and documentation for all nine areas are present. This is a file-presence review, not a technical validation of every diagram, link, assumption or deployment detail. Open each draw.io file and run Mermaid rendering / markdown link checks before publishing.
