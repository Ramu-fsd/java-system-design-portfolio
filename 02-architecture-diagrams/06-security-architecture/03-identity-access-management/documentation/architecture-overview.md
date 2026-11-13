# Architecture Overview — Identity and Access Management

## Objective
An enterprise IAM design spanning workforce SSO, customer identity, service identities, privileged access, provisioning, federation and access reviews.

## End-to-end view
Workforce users authenticate through corporate federation and MFA. Applications consume OIDC/SAML assertions and map identity to application roles or entitlements. Services use short-lived workload credentials. Privileged access is time-bound, approved, monitored and regularly reviewed.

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
