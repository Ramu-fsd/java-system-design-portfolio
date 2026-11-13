# Security and Zero-Trust Architecture Review Checklist

## Identity and access
- [ ] Authentication and authorization are separately designed.
- [ ] OAuth2/OIDC flow matches client type and threat model.
- [ ] JWT signature, issuer, audience, expiry, and allowed algorithms are validated.
- [ ] ID tokens are not accepted as API access tokens.
- [ ] Resource-level authorization prevents BOLA/IDOR.
- [ ] Identity propagation and token audience are documented.
- [ ] Publicly supplied identity headers are not trusted.

## Workload trust
- [ ] Service identities are unique and least-privileged.
- [ ] mTLS trust chains and certificate identity are validated.
- [ ] Application authorization remains enforced beyond mTLS.
- [ ] Network policies and egress controls limit blast radius.
- [ ] Broker and database access use scoped identities.

## Secrets and data
- [ ] Secrets are centralized and absent from source/images/logs.
- [ ] Rotation and rollback procedures are tested.
- [ ] Certificate expiry and renewal are monitored.
- [ ] Sensitive data is classified, minimized, encrypted, and masked.
- [ ] Privileged access and data exports are audited.

## Threats and delivery
- [ ] Threat model covers trust boundaries and abuse cases.
- [ ] Injection, SSRF, replay, privilege escalation, and DoS are considered.
- [ ] SAST, SCA, secret, container, and IaC scanning are included.
- [ ] Security exceptions have owners and expiry dates.
- [ ] Runtime security events are monitored and actionable.
