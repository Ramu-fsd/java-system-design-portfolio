# Technology Stack and Rationale

| Layer | Technology | Use |
|---|---|---|
| UI | React, TypeScript | Customer-facing web experience |
| Static delivery | S3 + CloudFront | Versioned static assets and edge delivery |
| DNS / edge | Route 53, AWS WAF | DNS routing and web threat filtering |
| API entry | Amazon API Gateway | API policies, throttling, routing and identity integration |
| Backend | Java 21, Spring Boot | Domain services and REST APIs |
| Runtime | Red Hat OpenShift on AWS (ROSA) | Container orchestration and enterprise platform controls |
| Messaging | Apache Kafka | Domain events and downstream integration |
| Cache | Redis | Cache-aside for eligible read data, rate-limit or ephemeral state where appropriate |
| Service data | PostgreSQL | Service-owned relational data and ACID transactions |
| Legacy integration | Oracle | Existing core-banking integration through an adapter |
| Secrets / keys | HashiCorp Vault, AWS KMS, internal PKI | Secret lifecycle, encryption keys and service certificates |
| CI/CD | Jenkins, Bitbucket | Build, test, scan, deploy and promote |
| Observability | OpenTelemetry, Prometheus, Grafana, Splunk | Metrics, tracing, dashboards and log analytics |

## Important qualifications

- Do not use Redis as the authoritative ledger or as the only store for financial state.
- Do not share a single database schema across independently owned services.
- Select Kafka hosting, PostgreSQL topology, Oracle connectivity and API Gateway integration mode based on operational ownership and regional constraints.
- Use an API gateway and ingress/ALB only where each has a distinct responsibility; avoid unnecessary network hops.
