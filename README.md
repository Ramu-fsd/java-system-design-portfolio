# Java System Design & Solution Architecture Portfolio

[![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Architecture](https://img.shields.io/badge/Focus-System%20Design%20%26%20Architecture-2F6FEB)](#repository-contents)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Repository](https://img.shields.io/badge/Portfolio-Public-success)](https://github.com/ramu-fsd/java-system-design-portfolio)

A practical portfolio of **System Design and Solution Architecture**, covering enterprise architecture, architecture patterns, design patterns, High-Level Design (HLD), Low-Level Design (LLD), Non-Functional Requirements (NFRs), performance engineering, and scalability.

The examples emphasize enterprise and financial-services use cases, with Java 21, Spring Boot, microservices, Kafka, databases, AWS, and OpenShift/ROSA concepts.

## About

This repository demonstrates architecture thinking and engineering practices expected of senior engineers, technical leads, and solution architects. It is organized from foundational learning and architecture concepts through end-to-end system designs, implementation-oriented LLD examples, and cross-cutting quality attributes.

**Author:** Rama Boya  
**Focus:** System Design, Solution Architecture, Java 21, Spring Boot, Microservices, Distributed Systems, Banking and Fintech Architecture

- **GitHub:** [ramu-fsd](https://github.com/ramu-fsd)
- **Repository:** [java-system-design-portfolio](https://github.com/ramu-fsd/java-system-design-portfolio)
- **LinkedIn:** [Rama Boya](https://www.linkedin.com/in/ramuboya)

## Repository Contents

The numbered folders below provide the recommended reading order.

| # | Area | Description |
|---:|---|---|
| 01 | [System Design Learning Path](01-system-design-learning-path/) | Structured roadmap, fundamentals, and system-design preparation methodology. |
| 02 | [Architecture Diagrams](02-architecture-diagrams/) | Enterprise, microservices, event-driven, banking/fintech, cloud, security, data, integration, deployment, HA and DR diagrams. |
| 03 | [Architecture Patterns](03-architecture-patterns/) | Microservices, distributed systems, resilience, data management, event-driven, integration, API, security, cloud-native and enterprise patterns. |
| 04 | [Design Patterns](04-design-patterns/) | Creational, structural, behavioral, concurrency, enterprise, Java, Spring Boot, distributed-system, DDD and architectural patterns. |
| 05 | [High-Level Design — Java](05-high-level-design-java/) | End-to-end system-design case studies, architecture views, APIs, data design, NFRs, security, deployment and ADRs. |
| 06 | [Low-Level Design — Java](06-low-level-design-java/) | Java 21-oriented object-oriented design examples, UML, sequence flows, Maven projects, and JUnit tests. |
| 07 | [Non-Functional Requirements](07-non-functional-requirements/) | Availability, performance, scalability, security, resilience, observability, DR, data integrity and fintech NFRs. |
| 08 | [Performance Engineering](08-performance/) | JVM, Spring Boot API, database, Redis, Kafka, concurrency, load testing, profiling and production troubleshooting. |
| 09 | [Scalability Engineering](09-scalability/) | Horizontal/vertical scaling, stateless services, database partitioning, caching, Kafka, HPA, backpressure and capacity planning. |

## Architecture and Technology Focus

| Category | Technologies / Concepts |
|---|---|
| Languages | Java 21 |
| Backend | Spring Framework, Spring Boot, REST APIs, Microservices |
| Architecture | HLD, LLD, Distributed Systems, Event-Driven Architecture, Domain-Driven Design |
| Messaging | Apache Kafka, consumer groups, partitioning, schema evolution |
| Databases | Oracle, PostgreSQL, DynamoDB, Redis |
| Cloud | AWS |
| Container Platform | OpenShift / ROSA on AWS |
| DevOps and Build | Jenkins, Maven, Terraform, Git |
| Security | OAuth 2.0, JWT, mTLS, PKI, HashiCorp Vault |
| Observability | Logs, metrics, distributed tracing, Splunk |
| Documentation | Markdown, Draw.io, Mermaid, Architecture Decision Records |

The technology list describes the subject matter covered by the portfolio; it should not be interpreted as a claim that every example integrates every listed technology.

## Architecture Documentation Approach

Where applicable, case studies use a consistent architecture-review structure:

1. Problem statement, business context, and scope
2. Functional requirements and key use cases
3. Non-functional requirements and measurable objectives
4. High-level architecture and component responsibilities
5. Interaction flows and API contracts
6. Data model, ownership, and consistency considerations
7. Security and trust boundaries
8. Deployment and infrastructure considerations
9. Observability and production operations
10. Architecture decisions, alternatives, trade-offs, and risks

## Diagrams and Documentation

The repository includes editable and text-based diagram formats where provided:

- **Draw.io (`.drawio`)** — editable architecture and UML diagrams.
- **Mermaid (`.mmd`)** — diagrams maintained as text.
- **Markdown (`.md`)** — architecture notes, case studies, checklists, and interview guides.

Open `.drawio` files with [diagrams.net](https://app.diagrams.net/). Mermaid files can be previewed in compatible Markdown viewers, including GitHub where supported.

## Getting Started

### Prerequisites

- Java 21 JDK for Java examples.
- Maven for projects that include a `pom.xml`.
- Git for cloning and version control.
- Draw.io / diagrams.net for editing Draw.io diagrams.
- A Mermaid-compatible Markdown viewer for Mermaid diagrams.

Verify Java and Maven:

```bash
java -version
javac -version
mvn -version
```

### Clone the repository

```bash
git clone https://github.com/ramu-fsd/java-system-design-portfolio.git
cd java-system-design-portfolio
```

### Suggested navigation

1. Start with `01-system-design-learning-path`.
2. Review architecture concepts and patterns in folders `02` through `04`.
3. Study the end-to-end HLD case studies in folder `05`.
4. Explore implementation-oriented LLD examples in folder `06`.
5. Review the quality attributes in folders `07`, `08`, and `09`.
6. Open the diagrams and use the checklists to practice architecture reviews.

Follow the README inside each topic or project for its specific build and execution instructions. Not every folder is an executable Java application.

## Engineering Principles Emphasized

- Design around business capabilities and explicit service ownership.
- Make quality attributes measurable and testable.
- Identify bottlenecks before scaling or tuning.
- Preserve data integrity, idempotency, and auditability in financial workflows.
- Apply timeouts, bounded retries, backpressure, and failure isolation.
- Treat caches as derived data unless explicitly designed otherwise.
- Design observability and operational recovery alongside application behavior.
- Document trade-offs and assumptions rather than presenting one design as universally correct.

## Important Notes

- This is a continuously evolving personal learning and engineering portfolio.
- Example capacity, latency, availability, and recovery targets are illustrative unless explicitly stated otherwise. Real targets must be agreed with business, security, risk, and operations stakeholders.
- Architecture examples are educational references, not production deployment instructions or compliance advice.
- Before publishing, ensure that no employer-confidential source code, internal diagrams, credentials, certificates, customer data, or private infrastructure details are included.

## Contributions and Maintenance

This is a personal portfolio repository. Suggestions, corrections, and improvements are welcome through GitHub issues or pull requests.

When adding material:
- Keep folder and file naming consistent.
- Include assumptions, trade-offs, and validation guidance.
- Prefer editable diagrams and source-controlled Mermaid diagrams.
- Do not commit generated build output, IDE metadata, secrets, or local environment files.
- Update the relevant topic README when adding or renaming content.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.

---

**Maintained by Rama Boya** · [GitHub](https://github.com/ramu-fsd) · [LinkedIn](https://www.linkedin.com/in/ramuboya)

