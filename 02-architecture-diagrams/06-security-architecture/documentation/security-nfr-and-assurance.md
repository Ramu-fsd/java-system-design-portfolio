# Security NFR and Assurance Template

| Area | Illustrative requirement | Verification |
|---|---|---|
| Authentication | MFA for workforce privileged access | Identity policy test |
| Authorization | Deny by default; resource-level checks | Negative/abuse tests |
| Transport | TLS 1.2+; mTLS on selected managed paths | TLS scan and certificate test |
| Secrets | No plaintext secrets in source, images or logs | Secret scanning and runtime audit |
| Vulnerability | Risk-based remediation SLA | Scanner evidence and exception review |
| Audit | Security-relevant events traceable to actor and correlation ID | SIEM test |
| Resilience | Credential/CA outage behavior documented | Failure-injection exercise |
| Recovery | Compromised credential can be revoked within agreed target | Incident drill |

Targets must be agreed with security, risk, platform and business owners; the table is a starting point, not a compliance assertion.
