# Security Architecture – Enterprise Banking Platform

## 1. Security objectives

- Authenticate customers and workloads with strong, verifiable identities.
- Authorize every sensitive business operation at the service boundary.
- Protect data in transit and at rest.
- Minimize credential exposure and automate secret / certificate lifecycle.
- Maintain auditable evidence for customer, service and privileged actions.
- Contain compromise through least privilege, network segmentation and workload isolation.

This is a reference design. The bank's security architecture, threat model, jurisdictional requirements and approved technology standards take precedence.

## 2. Customer authentication: OIDC and PingFederate

Illustrative browser flow:
1. React SPA initiates OpenID Connect Authorization Code Flow with PKCE against the bank's PingFederate identity platform.
2. The customer authenticates using bank-approved controls such as MFA and risk-based authentication.
3. The SPA receives an authorization code and exchanges it using the PKCE verifier.
4. The SPA sends a short-lived access token to the API over HTTPS.
5. API Gateway validates configured token properties, including signature, issuer, audience, expiry and required scopes/claims.
6. Backend services enforce business authorization using customer identity, account ownership, roles, transaction limits and contextual risk.

Do not put a client secret in a browser SPA. Use an approved OIDC client configuration and token storage approach. Consider a Backend-for-Frontend (BFF) with secure, HttpOnly, SameSite cookies if the bank's browser security model prefers server-managed tokens.

## 3. API authorization

Gateway-level controls:
- token validation / authorizer integration;
- rate limits, quotas and request-size limits;
- schema validation and threat filtering;
- route-level scope checks where supported;
- correlation and trace propagation.

Service-level controls:
- validate the caller's identity and permitted audience;
- enforce object-level authorization (for example, customer can access only entitled accounts);
- enforce operation-level permission and transaction limits;
- prevent mass assignment and insecure direct object references;
- validate business state transitions;
- use deny-by-default policies.

A valid JWT proves claims issued by a trusted authority; it does not by itself prove that the caller may debit a particular account.

## 4. Service-to-service identity and mTLS

- Use workload identities rather than shared static passwords wherever supported.
- Use mTLS for internal service connections when required by the trust model.
- Issue certificates from the bank-approved internal PKI or Vault PKI integration.
- Validate certificate chain, SAN / workload identity, validity and revocation policy.
- Rotate certificates before expiry and test renewal without service outage.
- Restrict service-to-service paths using OpenShift NetworkPolicy and platform controls.

mTLS provides mutual transport authentication and encryption; it does not replace application authorization. Services still need to authorize the requested business operation.

A normal public retail browser flow uses server-authenticated HTTPS. Do not require client-certificate mTLS for every public customer browser unless managed-device enrollment, certificate issuance, revocation and customer support are explicitly designed.

## 5. Vault, secrets and certificate lifecycle

Use HashiCorp Vault or the bank-approved secrets platform for:
- database credentials and dynamic credentials where supported;
- service secrets and third-party API credentials;
- PKI certificate issuance and renewal;
- controlled secret access with audit records.

Controls:
- no secrets in Git, Docker images, logs or plain-text configuration;
- least-privilege Vault policies bound to workload identity;
- short-lived credentials where feasible;
- automated rotation and tested application reload/reconnect behavior;
- separate administrative roles and approval for privileged operations;
- monitor lease expiry, renewal errors and unusual secret access.

AWS KMS / HSM-backed key controls may protect encryption keys. Vault and KMS have different responsibilities; define key ownership, wrapping, rotation and recovery explicitly.

## 6. AWS and OpenShift workload permissions

- Use AWS workload identity / IAM role integration supported by the chosen ROSA deployment model rather than distributing long-lived AWS access keys.
- Apply least-privilege IAM policies per workload.
- Use OpenShift service accounts, RBAC and namespace boundaries.
- Restrict pod-to-pod communication with NetworkPolicy where supported.
- Separate human administrator access from application identities.
- Audit privileged actions and cluster configuration changes.

## 7. Data and messaging security

### Databases
- TLS connections and encryption at rest.
- Separate database roles per service; no shared superuser credentials.
- Least-privilege schema/table permissions.
- Parameterized SQL and controlled migrations.
- Mask or tokenize sensitive data in non-production environments.
- Audit privileged access and sensitive data access.

### Kafka
- TLS for broker and client traffic.
- Strong client authentication (mTLS or approved SASL mechanism).
- Topic-level ACLs and distinct producer / consumer identities.
- Minimize personal and account data in event payloads.
- Schema validation and compatibility controls.
- Protect dead-letter topics and replay tooling with access controls and audit.

### Redis
- TLS and network isolation.
- Authentication / ACLs where supported.
- No authoritative financial ledger state in cache.
- Avoid caching sensitive data unless TTL, encryption, access and purge behavior are approved.

## 8. Logging, audit and monitoring

Record:
- authentication successes and failures;
- authorization denials;
- privileged operations and policy changes;
- secret and certificate lifecycle actions;
- security-relevant configuration changes;
- transfer ID, actor identity, action, outcome and correlation ID where appropriate.

Never log passwords, raw access tokens, private keys, full account identifiers or unnecessary personal data. Use masking and controlled access to logs. Send audit/security events to an appropriately protected central platform such as Splunk or the bank's SIEM.

## 9. Threat scenarios and controls

| Threat | Example | Mitigation |
|---|---|---|
| Token theft | Stolen browser token used by attacker | Short token lifetime, secure browser design, MFA, anomaly detection, revocation strategy |
| Broken object authorization | Customer changes account ID in request | Service-side ownership / entitlement check on every request |
| Credential leakage | Secret committed to repository | Secret scanning, Vault, rotation and incident response |
| Lateral movement | Compromised pod calls unrelated services | Workload identity, mTLS, NetworkPolicy, least privilege |
| Replay / duplicate transfer | Request replay after timeout | Idempotency key, request hash, durable uniqueness and audit |
| Kafka data exposure | Unauthorized consumer reads sensitive topic | TLS, authentication, topic ACLs, payload minimization |
| Certificate expiry | Internal calls fail after cert expiry | Automated renewal, expiry alerts and rotation tests |
| Privilege escalation | Over-permissive service account | RBAC review, least privilege, admission controls and audit |

## 10. Security review checklist

- [ ] OIDC flow and SPA/BFF pattern approved.
- [ ] Issuer, audience, signature and token lifetime validation defined.
- [ ] Object-level and transaction-level authorization enforced in services.
- [ ] mTLS trust model and certificate lifecycle documented.
- [ ] Vault policies and workload identity configured.
- [ ] Database and Kafka identities separated by service.
- [ ] Encryption at rest and in transit verified.
- [ ] Sensitive-data logging rules tested.
- [ ] Secrets scanning and image scanning in CI/CD.
- [ ] Security events reach SIEM with retention and access controls.
- [ ] Threat model and penetration test findings addressed.
