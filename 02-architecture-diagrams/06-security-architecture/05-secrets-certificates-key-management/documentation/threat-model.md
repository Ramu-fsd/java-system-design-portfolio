# Threat Model — Secrets, Certificates and Key Management

## Scope and assumptions
Scope includes identities, clients, edge components, APIs, workloads, data stores, secrets, certificates, keys, CI/CD and operational access. Validate assumptions with system owners and security stakeholders.

## Assets to protect
- Customer and employee identity data.
- Transaction, account and business data.
- Access tokens, refresh tokens, service credentials and private keys.
- Signing/encryption keys, audit records and deployment artifacts.
- Availability and integrity of critical services.

## Threat scenarios
| Threat | Example | Mitigations / evidence |
|---|---|---|
| Credential theft | Stolen user or service credential | MFA, short-lived credentials, anomaly detection, revocation drill |
| Broken authorization | User accesses another customer's object | Object-level authorization tests, deny-by-default policy |
| Token misuse | Replay, wrong audience or excessive lifetime | Signature/issuer/audience/expiry validation, token hygiene |
| Secret exposure | Credential in Git, image, logs or pipeline output | Secret scanning, Vault, redaction, rotation exercise |
| Lateral movement | Compromised workload reaches unrelated services | Network policy, workload identity, mTLS, segmentation |
| Supply-chain compromise | Vulnerable or tampered dependency/image | SBOM, signed artifacts, scanning, provenance and admission policy |
| Data exfiltration | Excessive export or unauthorized query | Least privilege, egress controls, DLP where applicable, audit analytics |
| Denial of service | API flood or resource exhaustion | WAF, quotas, rate limits, autoscaling guardrails, load tests |

## Security analysis method
Use STRIDE or an equivalent threat-modeling method. Record attacker capability, preconditions, impact, likelihood, existing controls, residual risk, owner and due date. Revisit after material architecture changes.
