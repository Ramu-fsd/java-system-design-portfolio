# System Design — Enterprise Architecture Learning Repository

A structured, practical system-design curriculum for senior Java engineers, technical leads, and Solution Architects. The examples emphasize enterprise and banking/fintech systems, with Java/Spring Boot microservices, Kafka, Redis, relational databases, AWS, OpenShift/Kubernetes, security, and production operations.

## Learning path

| # | Module | Focus |
|---:|---|---|
| 01 | System Design Fundamentals | Core concepts, architecture styles, trade-offs |
| 02 | Requirements and NFR Analysis | Functional requirements, NFRs, traceability |
| 03 | Capacity Estimation and Performance | TPS, concurrency, throughput, latency, capacity |
| 04 | API Design and Contracts | REST, versioning, pagination, errors, contracts |
| 05 | Data Modeling and Database Design | Relational modeling, indexing, consistency |
| 06 | Caching and Data Access Patterns | Redis, cache strategies, invalidation |
| 07 | Messaging and Event-Driven System Design | Kafka, event design, ordering, delivery |
| 08 | Distributed Transactions and Saga | Outbox, Saga, compensation, idempotency |
| 09 | Resilience and Fault Tolerance | Timeouts, retries, circuit breakers, bulkheads |
| 10 | Security and Zero-Trust Architecture | Identity, authorization, mTLS, secrets, trust boundaries |
| 11 | Observability and Production Operations | Logs, metrics, traces, SLOs, incidents, RCA |
| 12 | Deployment and Platform Architecture | CI/CD, containers, OpenShift, GitOps, Terraform |
| 13 | Scalability, High Availability and Disaster Recovery | Scaling, multi-AZ/region, RTO/RPO, failover |
| 14 | System Design Case Studies | End-to-end architecture exercises |

Each numbered module is maintained as a separate folder so it can be studied, reviewed, and extended independently.

## Repository structure

```text
system-design/
├── README.md
├── .gitignore
├── 01-system-design-fundamentals/
├── 02-requirements-and-nfr-analysis/
├── 03-capacity-estimation-and-performance/
├── 04-api-design-and-contracts/
├── 05-data-modeling-and-database-design/
├── 06-caching-and-data-access-patterns/
├── 07-messaging-and-event-driven-system-design/
├── 08-distributed-transactions-and-saga/
├── 09-resilience-and-fault-tolerance/
├── 10-security-and-zero-trust-architecture/
├── 11-observability-and-production-operations/
├── 12-deployment-and-platform-architecture/
├── 13-scalability-high-availability-and-disaster-recovery/
└── 14-system-design-case-studies/
```

Each module should normally contain:
- `README.md` — concepts, examples, diagrams, trade-offs, and exercises.
- `*-checklist.md` — review or production-readiness checklist.
- Optional diagrams, sample manifests, or supporting notes when they add value.

## Recommended study method

1. Read the module README and understand the concepts.
2. Re-draw the architecture diagrams yourself.
3. Apply each concept to a banking/fintech workflow.
4. Answer the architect-level questions without looking at the notes.
5. Complete the review checklist and record gaps.
6. Add your own implementation examples or diagrams in the relevant module folder.

## Architecture principles used throughout

- Start with business requirements and measurable NFRs.
- Identify the source of truth and service ownership.
- Make consistency and transaction boundaries explicit.
- Design for retries, duplicates, partial failure, and unknown outcomes.
- Secure every trust boundary and minimize sensitive data exposure.
- Observe business outcomes as well as infrastructure health.
- Treat deployment, rollback, reconciliation, and disaster recovery as architecture concerns.
- State assumptions and validate numerical targets with business and operations teams.

## Technology context

Examples may use Java 21, Spring Boot, Kafka, Redis, PostgreSQL/Oracle, AWS, OpenShift/Kubernetes, Jenkins, Bitbucket, Terraform, Vault, and common observability patterns. These are example technologies, not mandatory dependencies for every design.

## Diagrams

Use Mermaid code blocks for diagrams that should remain text-based and version-controlled. Keep diagrams close to the module they explain. If adding exported images or editable diagram files, include the source file where practical.

## Contributing to your own learning repository

- Keep each topic in the appropriate numbered module.
- Prefer focused commits with meaningful messages.
- Do not commit credentials, tokens, private certificates, local environment files, build outputs, or customer data.
- Add sources and assumptions when documenting externally derived technical details.
- Update this index when adding a new numbered module.

## Git workflow

From the repository root:

```powershell
git status
git add .\system-design
git commit -m "docs: update system design learning materials"
git push
```

For smaller changes, stage only the module or files you changed.

## Disclaimer

This repository is a learning and interview-preparation resource. Architecture examples are illustrative. Production designs require organization-specific security, compliance, risk, capacity, availability, and operational review.
