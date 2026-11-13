# Enterprise Security Architecture

A layered security reference architecture for a regulated enterprise: identity, edge protection, application controls, workload isolation, data protection, monitoring and response.

## Included assets
- `diagrams/high-level-security-architecture.drawio` — editable context and trust-boundary view.
- `diagrams/security-control-and-trust-flow.drawio` — editable control and request-flow view.
- `mermaid/high-level-security-architecture.mmd` — text-based architecture.
- `mermaid/security-request-or-lifecycle-flow.mmd` — sequence/flow view.
- `documentation/` — overview, threat model, controls, operations and architecture decisions.

## Architecture summary
Users and managed clients enter through DNS, WAF and controlled ingress. Identity is established through the enterprise IdP; APIs enforce token validation and authorization. Workloads run on ROSA/OpenShift on AWS with network segmentation, workload identity, Vault-backed secrets, encrypted data stores and centralized telemetry.

## Key principle
Use defense in depth rather than a single perimeter. Separate user identity, workload identity and privileged administration. Treat trust boundaries explicitly and make security controls observable.

## Review questions
1. What are the trust boundaries and protected assets?
2. Which identities are involved, and how are they authenticated?
3. Where is authorization enforced and audited?
4. How are secrets, certificates and keys issued, rotated and revoked?
5. How will detection, containment and recovery be tested?
