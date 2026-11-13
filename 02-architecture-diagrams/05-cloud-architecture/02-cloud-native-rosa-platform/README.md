# Cloud-Native Microservices on ROSA

**Domain:** Enterprise Java microservices

## Business context
Run Java 21 and Spring Boot microservices on Red Hat OpenShift Service on AWS, integrating managed AWS services, Kafka, enterprise identity and delivery pipelines.

## Main components
- **Web / API Clients** — edge / platform / workload component.
- **Route 53 / WAF / ALB** — edge / platform / workload component.
- **ROSA Ingress / Router** — edge / platform / workload component.
- **Spring Boot Services** — edge / platform / workload component.
- **Kafka / Confluent** — edge / platform / workload component.
- **RDS / PostgreSQL** — data / storage component.
- **Vault / PKI** — edge / platform / workload component.
- **Jenkins / Registry** — edge / platform / workload component.
- **Splunk / Metrics / Traces** — edge / platform / workload component.

## Architecture focus
This case study uses ROSA/OpenShift on AWS, not EKS. Distinguish AWS infrastructure responsibilities from OpenShift platform and application-team responsibilities. Autoscaling must consider pod resources, node capacity, DB pools, Kafka partitions and downstream limits.

## Diagrams
- `diagrams/high-level-architecture.drawio`
- `diagrams/component-and-network-view.drawio`
- `mermaid/high-level-architecture.mmd`
- `mermaid/request-or-failure-flow.mmd`

## Documentation
- Architecture overview
- Network and connectivity
- Security and identity
- NFR, resilience and operations
- Architecture Decision Records

Reference design only. Confirm regional availability, product constraints, enterprise standards and actual workload requirements before implementation.
