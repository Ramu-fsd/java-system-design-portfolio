# Cloud-Native Microservices on ROSA — Architecture Overview

## Business context
Run Java 21 and Spring Boot microservices on Red Hat OpenShift Service on AWS, integrating managed AWS services, Kafka, enterprise identity and delivery pipelines.

## Components
- **Web / API Clients** — edge / platform / workload component.
- **Route 53 / WAF / ALB** — edge / platform / workload component.
- **ROSA Ingress / Router** — edge / platform / workload component.
- **Spring Boot Services** — edge / platform / workload component.
- **Kafka / Confluent** — edge / platform / workload component.
- **RDS / PostgreSQL** — data / storage component.
- **Vault / PKI** — edge / platform / workload component.
- **Jenkins / Registry** — edge / platform / workload component.
- **Splunk / Metrics / Traces** — edge / platform / workload component.

## Main flow
1. Client or upstream system resolves the approved DNS name.
2. Edge and network controls apply the intended ingress and inspection policy.
3. Requests reach the correct application entry point: CDN/static origin, API gateway, load balancer or OpenShift ingress.
4. Workloads authenticate and authorize requests, apply domain logic and access only their owned data.
5. Asynchronous workloads use queues/events where decoupling and buffering are required.
6. Logs, metrics, traces and security events flow to centralized monitoring.
7. Recovery procedures restore service and data according to business-approved RTO/RPO.

## Architecture-specific considerations
This case study uses ROSA/OpenShift on AWS, not EKS. Distinguish AWS infrastructure responsibilities from OpenShift platform and application-team responsibilities. Autoscaling must consider pod resources, node capacity, DB pools, Kafka partitions and downstream limits.

## Responsibility model
Separate cloud provider responsibilities, enterprise platform/network/security responsibilities and application-team responsibilities. Explicitly document shared-service ownership and escalation paths.
