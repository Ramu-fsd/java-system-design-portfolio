# 10 — Security and Zero-Trust Architecture

This module covers security architecture for distributed enterprise applications, with banking and fintech examples. It focuses on identity, authentication, authorization, OAuth 2.0, OpenID Connect, JWT, mTLS, service identity, secrets, threat modelling, and secure API design.

Security requirements and controls must be aligned with the organization's security architecture, regulatory obligations, identity provider, cryptographic standards, and platform policies. The examples here are design guidance, not a substitute for a formal security assessment.

## Learning objectives

- Apply zero-trust principles to users, workloads, devices, and service-to-service calls.
- Distinguish authentication from authorization.
- Understand OAuth 2.0, OpenID Connect, access tokens, and JWT validation.
- Design service identity and mTLS trust.
- Apply least privilege and resource-level authorization.
- Manage secrets, certificates, and key rotation.
- Identify common API and microservice threats.
- Include security controls in architecture diagrams and delivery pipelines.

## 1. Zero-trust principles

Zero trust means no implicit trust based only on network location. Every access request should be evaluated using identity, policy, context, and resource sensitivity.

Core principles:
- Verify explicitly.
- Apply least privilege.
- Assume breach and limit blast radius.
- Authenticate and authorize each relevant access path.
- Continuously monitor access and security posture.
- Protect data in transit and at rest.

A service running inside a private subnet or Kubernetes cluster is not automatically trusted.

## 2. Authentication vs authorization

- **Authentication:** establishes who or what the caller is.
- **Authorization:** determines what that identity may do on a specific resource under a policy.

Example:
- A customer successfully authenticates.
- The token identifies the customer.
- The payment API checks whether that customer is entitled to debit the requested source account and perform the requested operation.

A valid JWT does not prove that the caller owns every account ID they submit.

## 3. OAuth 2.0 and OpenID Connect

OAuth 2.0 is an authorization framework. OpenID Connect (OIDC) adds an identity layer on top of OAuth 2.0.

Common concepts:
- Authorization server / identity provider.
- Client application.
- Resource owner.
- Resource server / API.
- Access token.
- Refresh token.
- ID token (OIDC).
- Scopes, claims, audiences, and token expiry.

Typical browser-based flow:
1. User is redirected to the identity provider.
2. User authenticates and grants/receives authorization according to policy.
3. Client receives an authorization code.
4. Client exchanges the code using the appropriate secure flow, commonly Authorization Code with PKCE for public clients.
5. Client obtains tokens and calls the API with an access token.
6. API validates token and applies authorization policy.

Do not use an ID token as an API access token. Validate the token type and intended audience.

## 4. JWT validation

A JWT is a token format; it is not automatically encrypted. A signed JWT commonly provides integrity and issuer authenticity, while its payload may be readable by anyone holding it.

A resource server should validate:
- Signature using trusted issuer keys.
- Issuer (`iss`).
- Audience (`aud`).
- Expiry (`exp`) and not-before (`nbf`) where present.
- Allowed algorithms and key types.
- Required scopes/claims.
- Token type and intended use.
- Key rotation and JWKS refresh behavior.

Do not merely Base64-decode a JWT and trust its claims. Never accept `alg=none` or arbitrary algorithms. Avoid logging full tokens.

## 5. Service-to-service identity and mTLS

Mutual TLS authenticates both ends of a TLS connection using certificates. It can provide workload identity at the transport layer.

Typical flow:
1. Workload A obtains a certificate from an approved internal PKI or workload identity system.
2. Workload A connects to Workload B using TLS.
3. B validates A's certificate chain, validity, identity, and policy.
4. A validates B's certificate and identity.
5. The connection is established only if trust and policy checks succeed.

mTLS does not replace application authorization. A trusted service certificate should not automatically grant access to every API or data object.

For a public browser-to-application flow, do not assume the browser possesses an internal workload certificate. Commonly, the user authenticates through OIDC and the backend workloads use mTLS for internal service-to-service communication. Client certificates for end users are a separate use case with additional device and certificate lifecycle requirements.

## 6. Identity propagation and trust boundaries

Decide whether downstream services:
- Validate the original user access token.
- Receive a token exchanged for a narrower audience.
- Receive trusted identity context from a gateway under a verifiable mechanism.
- Use workload identity for service authorization.

Never trust arbitrary identity headers from the public internet. Strip or overwrite externally supplied identity headers at a trusted boundary. Define token audience, scope, lifetime, and delegation rules.

Architecture diagrams should show:
- User-to-edge trust boundary.
- Identity provider.
- API gateway / ingress.
- Workload identity and internal mTLS.
- Service authorization checks.
- Database and broker access controls.
- Secrets and certificate management.

## 7. Secrets and certificate lifecycle

Secrets include:
- Database credentials.
- API keys.
- Signing keys.
- Client secrets.
- TLS private keys and certificates.
- Broker credentials.

Controls:
- Centralized secret management (for example, an approved Vault deployment).
- Least-privilege access policies.
- Dynamic credentials where supported.
- Automated rotation with overlap and rollback planning.
- Short-lived certificates where possible.
- Audit of secret access.
- No secrets in source control, container images, logs, or plain configuration files.

Certificate lifecycle:
1. Issue through approved CA/PKI.
2. Distribute securely to the workload.
3. Validate identity and trust chain.
4. Rotate before expiry.
5. Support overlapping trust during planned rotation.
6. Revoke or block compromised credentials.
7. Monitor expiry and failed renewal.

Rotation must be tested end to end. A new secret that is not loaded by the running workload is not an effective rotation.

## 8. API and microservice security threats

| Threat | Example | Mitigation |
|---|---|---|
| BOLA / IDOR | Customer changes account ID in request | Resource-level authorization and ownership checks |
| Broken function authorization | Customer invokes an admin endpoint | Role/scope and policy checks at the service |
| Token theft/replay | Stolen bearer token reused | Short lifetimes, secure storage, sender constraints where supported, monitoring |
| Injection | Untrusted input reaches SQL or command execution | Parameterized queries, validation, safe APIs |
| Excessive data exposure | API returns full customer profile unnecessarily | Response minimization and field-level policy |
| Mass assignment | Client updates protected status field | Explicit request DTOs and allowlisted fields |
| SSRF | User-controlled URL triggers internal request | Egress controls, allowlists, safe URL resolution |
| Secret leakage | Token/password appears in logs | Redaction, secure logging, secret scanning |
| Denial of service | High request rate exhausts service | Rate limits, quotas, bounded work, WAF and capacity controls |

## 9. Data protection

- Classify data and identify sensitive fields.
- Encrypt data in transit and at rest using approved algorithms and key management.
- Minimize collection and retention.
- Mask or tokenize sensitive data where appropriate.
- Restrict database, object-store, and analytics access.
- Avoid putting sensitive personal or payment data into logs and events unnecessarily.
- Define backup encryption and restore access controls.
- Audit privileged access and data exports.

## 10. Secure architecture for a banking API

Illustrative flow:
1. Customer browser/mobile app authenticates through the approved identity provider using OIDC.
2. Client calls the public API edge with an access token.
3. WAF and API gateway enforce edge protections, token validation or trusted identity integration, quotas, and routing.
4. Payment service validates token audience/scopes and performs resource-level authorization.
5. Payment service calls internal services using workload identity and mTLS where required.
6. Services access databases and Kafka using least-privilege identities.
7. Secrets and certificates are retrieved/renewed through approved management systems.
8. Security events and audit trails are sent to approved monitoring systems.

The gateway is not the only authorization layer. Each service must protect its own resources and business operations.

## 11. Threat modelling

Use a structured approach such as STRIDE:
- Spoofing
- Tampering
- Repudiation
- Information disclosure
- Denial of service
- Elevation of privilege

For each component and data flow:
1. Identify assets and trust boundaries.
2. Identify entry points and data flows.
3. List threats and abuse cases.
4. Assess likelihood and impact.
5. Select preventive, detective, and responsive controls.
6. Assign owners and validation evidence.
7. Revisit threats after architecture changes.

Include business abuse cases such as payment replay, beneficiary manipulation, unauthorized account access, and privilege escalation.

## 12. Security in CI/CD and runtime

Pipeline controls:
- Secret scanning.
- Static application security testing (SAST).
- Software composition analysis (SCA).
- Container image scanning.
- Infrastructure-as-code scanning.
- Signed and traceable build artifacts where supported.
- Dependency and base-image patch policy.
- Environment promotion and approval controls.

Runtime controls:
- Least-privilege service accounts.
- Network policies and egress controls.
- Pod/container security controls.
- Runtime vulnerability and threat monitoring.
- Centralized audit and security event monitoring.
- Regular access reviews and credential rotation.

Security gates should have owners, severity thresholds, exception expiry, and auditable approvals.

## 13. Architect-level interview questions

1. Explain zero trust in a microservices environment.
2. What is the difference between OAuth 2.0 and OIDC?
3. Access token vs ID token: what is the difference?
4. How should a resource server validate a JWT?
5. What is the role of `iss`, `aud`, `exp`, scopes, and JWKS?
6. How does mTLS work between services?
7. Does mTLS replace authorization?
8. How would you secure a public browser application when internal services require mTLS?
9. How do you rotate Vault-managed database credentials without downtime?
10. How do you prevent BOLA/IDOR in account APIs?
11. How should identity be propagated across service boundaries?
12. How do you incorporate threat modelling and security checks into CI/CD?

## Suggested hands-on deliverables

- `zero-trust-reference-architecture.md`
- `oauth2-oidc-and-jwt-validation.md`
- `mtls-and-internal-pki-design.md`
- `vault-secrets-and-rotation.md`
- `banking-api-threat-model.md`
- `security-review-checklist.md`

## Next module

`11-observability-and-production-operations` — logs, metrics, traces, SLIs/SLOs, alerting, incident management, and production readiness.
