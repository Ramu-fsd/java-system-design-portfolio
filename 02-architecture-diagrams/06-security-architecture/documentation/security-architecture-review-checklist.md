# Security Architecture Review Checklist

## Scope and risk
- [ ] Business assets, data classification and threat actors identified.
- [ ] Trust boundaries and data flows documented.
- [ ] Threat model reviewed and residual risks assigned.

## Identity and authorization
- [ ] Human, customer, partner and workload identities are distinct.
- [ ] MFA and privileged access controls are defined.
- [ ] Token issuer, audience, lifetime, key rotation and revocation are defined.
- [ ] Object-level and business authorization are enforced server-side.

## Network, application and data
- [ ] Ingress, egress, DNS and segmentation are documented.
- [ ] TLS termination and mTLS use cases are explicit.
- [ ] Sensitive data is encrypted and minimized.
- [ ] Rate limiting, replay protection and input validation are addressed.

## Secrets and platform
- [ ] Vault/secret access is scoped, audited and rotated.
- [ ] Certificate and key lifecycle includes renewal and revocation.
- [ ] ROSA/OpenShift RBAC, network policies and image controls are addressed.
- [ ] CI/CD includes scanning, signing and approval controls.

## Operations
- [ ] Security events reach SIEM with useful context.
- [ ] Incident response, evidence preservation and notification paths exist.
- [ ] Rotation, revocation and isolation drills are scheduled.
- [ ] Exceptions have owners, expiry dates and risk acceptance.
