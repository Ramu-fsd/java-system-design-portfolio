# 06 — Security Architecture

A solution-architect portfolio covering enterprise security, banking API security, IAM, zero trust, and secrets/certificates/key management.

## Case studies
- [Enterprise Security Architecture](./01-enterprise-security-architecture/README.md)
- [Banking API Security](./02-banking-api-security/README.md)
- [Identity and Access Management](./03-identity-access-management/README.md)
- [Zero Trust Security Architecture](./04-zero-trust-security-architecture/README.md)
- [Secrets, Certificates and Key Management](./05-secrets-certificates-key-management/README.md)

## How to use this portfolio
- Open the Draw.io files with diagrams.net; the `.drawio` files are editable XML diagrams.
- Preview Mermaid `.mmd` files in GitHub or a Mermaid-compatible editor.
- Treat controls, thresholds and architecture choices as reference patterns; validate them against organizational policy, threat models, regulatory obligations and platform capabilities.
- These are architecture reference case studies, not deployable production configurations.

## Architecture principles
- Defense in depth, least privilege and explicit trust boundaries.
- Separate customer, workforce, service and privileged identities.
- Enforce authorization at API, resource and business-operation levels.
- Encrypt data in transit and at rest; govern key and certificate lifecycles.
- Centralize security telemetry while protecting sensitive log data.
- Test detection, containment, recovery and credential rotation—not just preventive controls.
