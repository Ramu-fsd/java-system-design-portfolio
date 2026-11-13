# Cloud-Native Patterns

## Purpose
A practical reference for selecting, implementing and reviewing cloud-native in enterprise systems.

## Pattern catalogue
- **Sidecar**
- **Service Discovery**
- **Health Probes**
- **Autoscaling**
- **Immutable Infrastructure**
- **Externalized Configuration**
- **Graceful Shutdown**

## Running case study
Spring Boot services run on ROSA/OpenShift on AWS. Kubernetes readiness, liveness and startup probes have distinct purposes; HPA scales on meaningful signals while respecting database connection and Kafka partition limits. Deploy immutable images through a controlled CI/CD pipeline.

## Contents
- `diagrams/` — editable Draw.io reference diagram
- `mermaid/` — text-based diagram source
- `documentation/` — overview, trade-offs, implementation guidance and ADR
- `examples/` — Java/Spring-oriented implementation sketch where applicable

## Review questions
1. What business capability or failure mode does the pattern address?
2. What consistency, latency, availability and operational trade-offs does it introduce?
3. What is the failure and recovery behavior?
4. How are security, observability, capacity and ownership handled?
5. What simpler alternative was considered?
