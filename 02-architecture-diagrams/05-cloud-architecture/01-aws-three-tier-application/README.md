# AWS Three-Tier Application

**Domain:** Enterprise web application

## Business context
Host a resilient web application with static frontend assets, secure API entry, horizontally scalable application services and managed relational persistence.

## Main components
- **Browser / Mobile Client** — edge / platform / workload component.
- **Route 53** — edge / platform / workload component.
- **CloudFront + WAF** — edge / platform / workload component.
- **S3 Static Web Assets** — data / storage component.
- **Application Load Balancer** — edge / platform / workload component.
- **EC2 / Container App Tier** — edge / platform / workload component.
- **RDS Multi-AZ** — data / storage component.
- **ElastiCache / Redis** — data / storage component.
- **CloudWatch / Audit** — edge / platform / workload component.

## Architecture focus
Use CloudFront and S3 for static assets, while API traffic follows an authenticated path to application services. ALB and API Gateway are not interchangeable; include API Gateway only when API-specific governance/features justify it.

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
