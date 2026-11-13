# Banking API Security

A secure API platform for digital banking and payment use cases, covering customer authentication, OAuth/OIDC, JWT validation, authorization, abuse protection and service-to-service trust.

## Included assets
- `diagrams/high-level-security-architecture.drawio` — editable context and trust-boundary view.
- `diagrams/security-control-and-trust-flow.drawio` — editable control and request-flow view.
- `mermaid/high-level-security-architecture.mmd` — text-based architecture.
- `mermaid/security-request-or-lifecycle-flow.mmd` — sequence/flow view.
- `documentation/` — overview, threat model, controls, operations and architecture decisions.

## Architecture summary
A browser or mobile client uses HTTPS and an OIDC authorization flow with the enterprise identity provider. The API edge applies WAF, throttling and threat controls. The API gateway validates token claims and routes requests. Services perform object-level and business authorization, then call downstream services using workload identity and mTLS where appropriate.

## Key principle
A valid JWT proves an authenticated context, not permission to perform every operation. Enforce authorization at the resource and business-operation level; use idempotency and audit controls for money movement.

## Review questions
1. What are the trust boundaries and protected assets?
2. Which identities are involved, and how are they authenticated?
3. Where is authorization enforced and audited?
4. How are secrets, certificates and keys issued, rotated and revoked?
5. How will detection, containment and recovery be tested?
