# Architecture Overview — Secrets, Certificates and Key Management

## Objective
A lifecycle architecture for application secrets, TLS certificates, internal PKI, encryption keys, rotation, revocation, audit and emergency response.

## End-to-end view
Applications authenticate to Vault using an approved workload identity. Vault issues or brokers short-lived credentials and certificates where supported. Internal PKI manages service certificates; TLS termination points and trust bundles are governed. KMS/HSM-backed keys protect data encryption keys and key operations.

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
