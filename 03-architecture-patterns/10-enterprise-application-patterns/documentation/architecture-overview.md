# Enterprise Application Patterns — Architecture Overview

## Context
A banking domain starts as a modular monolith or a set of bounded contexts with explicit application, domain and infrastructure boundaries. Extract services only when independent deployment, scaling, ownership or fault isolation justifies the operational cost.

## Selection guidance
Choose a pattern because a specific quality attribute or business constraint requires it—not because it is fashionable. Define the problem, constraints, boundaries and measurable outcomes first.

## Design considerations
- **Consistency:** identify the source of truth and where eventual consistency is acceptable.
- **Availability:** define dependency behavior, degraded modes and recovery ownership.
- **Performance:** quantify throughput, concurrency, latency percentiles and resource limits.
- **Security:** apply least privilege, authenticated communication, input validation and data classification.
- **Operations:** provide logs, metrics, traces, alerts, runbooks and tested rollback/recovery.

## Enterprise implementation context
Use Java 21 and Spring Boot for service examples; Kafka/Confluent for event integration where justified; PostgreSQL/Oracle for transactional data; Redis for cache; and ROSA/OpenShift on AWS for container orchestration. Select cloud services according to requirements and platform standards.
