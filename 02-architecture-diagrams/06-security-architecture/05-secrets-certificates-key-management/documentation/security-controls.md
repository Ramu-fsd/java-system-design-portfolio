# Security Controls — Secrets, Certificates and Key Management

## Identity and access
- Use OIDC/OAuth 2.0 for modern user/API authorization flows; use SAML only where federation compatibility requires it.
- Validate token signature, issuer, audience, expiry, not-before and allowed algorithms.
- Enforce authorization server-side, including tenant/object ownership and transaction limits.
- Use MFA and conditional access for workforce and privileged identities.
- Use workload identity and short-lived credentials instead of embedded static secrets.

## Network and transport
- TLS 1.2+ (prefer TLS 1.3 where supported) for external and internal sensitive traffic.
- mTLS for managed service-to-service or machine clients when certificate lifecycle is operationally supported.
- Do not assume a public browser can present an enterprise client certificate in ordinary customer journeys.
- Segment workloads and restrict ingress/egress; explicitly document DNS, routing and firewall ownership.

## Application and data
- Validate input and output; use parameterized database access.
- Apply rate limits, quotas, replay protections and idempotency to sensitive operations.
- Encrypt sensitive data at rest; classify data and minimize retention.
- Keep secrets out of code, images, Terraform state and logs.

## Platform and supply chain
- Scan source, dependencies, container images and IaC.
- Use signed build artifacts and controlled deployment promotion.
- Apply Kubernetes/OpenShift RBAC, namespace isolation, network policies and admission controls.
- Patch base images and runtime components under a defined SLA.

## Assurance
Map each control to an owner, implementation location, test/evidence, exception process and review cadence.
