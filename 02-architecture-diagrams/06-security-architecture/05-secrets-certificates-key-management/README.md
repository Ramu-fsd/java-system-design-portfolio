# Secrets, Certificates and Key Management

A lifecycle architecture for application secrets, TLS certificates, internal PKI, encryption keys, rotation, revocation, audit and emergency response.

## Included assets
- `diagrams/high-level-security-architecture.drawio` — editable context and trust-boundary view.
- `diagrams/security-control-and-trust-flow.drawio` — editable control and request-flow view.
- `mermaid/high-level-security-architecture.mmd` — text-based architecture.
- `mermaid/security-request-or-lifecycle-flow.mmd` — sequence/flow view.
- `documentation/` — overview, threat model, controls, operations and architecture decisions.

## Architecture summary
Applications authenticate to Vault using an approved workload identity. Vault issues or brokers short-lived credentials and certificates where supported. Internal PKI manages service certificates; TLS termination points and trust bundles are governed. KMS/HSM-backed keys protect data encryption keys and key operations.

## Key principle
Never commit secrets or private keys to source control, container images, logs or plaintext configuration. Rotation must include consumers, overlap windows, rollback, revocation and evidence of successful adoption.

## Review questions
1. What are the trust boundaries and protected assets?
2. Which identities are involved, and how are they authenticated?
3. Where is authorization enforced and audited?
4. How are secrets, certificates and keys issued, rotated and revoked?
5. How will detection, containment and recovery be tested?
