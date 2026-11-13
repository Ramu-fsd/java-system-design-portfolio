# AWS Three-Tier Application — Architecture Overview

## Business context
Host a resilient web application with static frontend assets, secure API entry, horizontally scalable application services and managed relational persistence.

## Components
- **Browser / Mobile Client** — edge / platform / workload component.
- **Route 53** — edge / platform / workload component.
- **CloudFront + WAF** — edge / platform / workload component.
- **S3 Static Web Assets** — data / storage component.
- **Application Load Balancer** — edge / platform / workload component.
- **EC2 / Container App Tier** — edge / platform / workload component.
- **RDS Multi-AZ** — data / storage component.
- **ElastiCache / Redis** — data / storage component.
- **CloudWatch / Audit** — edge / platform / workload component.

## Main flow
1. Client or upstream system resolves the approved DNS name.
2. Edge and network controls apply the intended ingress and inspection policy.
3. Requests reach the correct application entry point: CDN/static origin, API gateway, load balancer or OpenShift ingress.
4. Workloads authenticate and authorize requests, apply domain logic and access only their owned data.
5. Asynchronous workloads use queues/events where decoupling and buffering are required.
6. Logs, metrics, traces and security events flow to centralized monitoring.
7. Recovery procedures restore service and data according to business-approved RTO/RPO.

## Architecture-specific considerations
Use CloudFront and S3 for static assets, while API traffic follows an authenticated path to application services. ALB and API Gateway are not interchangeable; include API Gateway only when API-specific governance/features justify it.

## Responsibility model
Separate cloud provider responsibilities, enterprise platform/network/security responsibilities and application-team responsibilities. Explicitly document shared-service ownership and escalation paths.
