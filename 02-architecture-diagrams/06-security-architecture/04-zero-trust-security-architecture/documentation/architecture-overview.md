# Architecture Overview — Zero Trust Security Architecture

## Objective
A zero-trust reference model for hybrid cloud applications, applying explicit verification, least privilege, device/workload posture, segmentation and continuous monitoring.

## End-to-end view
Every access request is evaluated using identity, device or workload posture, resource sensitivity, context and policy. Network location alone does not grant trust. East-west traffic is segmented, service identity is verified, and policy decisions are logged for continuous risk evaluation.

## Trust boundaries
- External client / untrusted network.
- Edge and ingress control plane.
- Identity provider and token issuer.
- Application/API workload zone.
- Data and key-management zone.
- Administrative and observability plane.

## Core components
- DNS and edge protection (enterprise DNS, WAF, rate limiting).
- Identity provider (OIDC/OAuth 2.0; SAML where federation requires it).
- API gateway / ingress and application authorization.
- ROSA/OpenShift workloads on AWS where container orchestration is required.
- Vault for secrets and dynamic credentials; internal PKI for service certificates.
- KMS/HSM-backed key services, encrypted data stores and centralized security telemetry.

## Deployment considerations
Use private subnets and controlled ingress for workloads. Separate production and non-production accounts/projects. Apply infrastructure as code, policy checks and reviewed pipeline promotion. Keep break-glass access tightly controlled and monitored.
