# Security Architecture Decisions

## ADR-SEC-001: Use OIDC Authorization Code with PKCE for browser sign-in

**Decision:** Use the bank identity provider (PingFederate in this reference) with OIDC Authorization Code Flow + PKCE for the React browser client.

**Reason:** Avoids embedding a client secret in a public browser application and uses a standard delegated identity flow.

**Trade-off:** Token lifecycle, browser storage and logout behavior require careful design. A BFF may be preferred under the bank's security standards.

## ADR-SEC-002: Enforce authorization in domain services

**Decision:** Gateway authentication is not the only authorization layer. Each service checks business permissions and resource ownership.

**Reason:** Prevents a valid token from being treated as blanket access to all customer or account resources.

**Trade-off:** Authorization policy must be consistently implemented, tested and observed across services.

## ADR-SEC-003: Use workload identity and mTLS for internal trust

**Decision:** Authenticate service workloads and encrypt internal traffic; use mTLS where required.

**Reason:** Reduces reliance on shared credentials and improves service identity assurance.

**Trade-off:** Certificate issuance, rotation, trust bundles and failure handling become operational requirements.

## ADR-SEC-004: Centralize secrets and PKI lifecycle

**Decision:** Use Vault / approved secrets management and internal PKI integration for secrets and certificates.

**Reason:** Avoids static credentials in source code and supports audit and rotation.

**Trade-off:** Vault availability and renewal behavior become dependencies; applications need resilient lease and certificate renewal logic.

## ADR-SEC-005: Minimize sensitive data in events and logs

**Decision:** Kafka messages and logs carry only the data required for downstream processing and investigation.

**Reason:** Limits exposure and reduces data governance burden.

**Trade-off:** Consumers may need secure reference lookups, adding calls and access-control requirements.
