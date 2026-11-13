# Architecture Decision Records — Secrets, Certificates and Key Management

## ADR-001: Central identity federation
**Decision:** Use the enterprise identity provider for workforce/customer federation as appropriate, with application-level authorization.
**Rationale:** Centralizes authentication policy without coupling every service to identity-provider internals.
**Trade-offs:** IdP availability and integration become critical dependencies; define caching, token lifetime and outage behavior.

## ADR-002: Separate human and workload identities
**Decision:** Use user identities for people and workload identities for services.
**Rationale:** Limits credential sharing and enables scoped, short-lived machine credentials.
**Trade-offs:** Requires platform identity integration and lifecycle automation.

## ADR-003: Vault and managed key services
**Decision:** Use Vault for secrets/dynamic credentials and approved KMS/HSM services for cryptographic key operations.
**Rationale:** Separates secret lifecycle from application code and supports centralized audit.
**Trade-offs:** Runtime dependency, availability design and recovery procedures must be addressed.

## ADR-004: Explicit service trust
**Decision:** Use mTLS for managed service-to-service paths where justified; use HTTPS and token-based user authentication for browser journeys.
**Rationale:** Distinguishes machine identity from end-user identity.
**Trade-offs:** Certificate issuance, renewal, trust bundle distribution and revocation need automation.
