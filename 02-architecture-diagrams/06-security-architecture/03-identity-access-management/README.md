# Identity and Access Management

An enterprise IAM design spanning workforce SSO, customer identity, service identities, privileged access, provisioning, federation and access reviews.

## Included assets
- `diagrams/high-level-security-architecture.drawio` — editable context and trust-boundary view.
- `diagrams/security-control-and-trust-flow.drawio` — editable control and request-flow view.
- `mermaid/high-level-security-architecture.mmd` — text-based architecture.
- `mermaid/security-request-or-lifecycle-flow.mmd` — sequence/flow view.
- `documentation/` — overview, threat model, controls, operations and architecture decisions.

## Architecture summary
Workforce users authenticate through corporate federation and MFA. Applications consume OIDC/SAML assertions and map identity to application roles or entitlements. Services use short-lived workload credentials. Privileged access is time-bound, approved, monitored and regularly reviewed.

## Key principle
Keep authentication, authorization, provisioning and privileged access distinct. Prefer least privilege, short-lived credentials, strong lifecycle governance and auditable access decisions.

## Review questions
1. What are the trust boundaries and protected assets?
2. Which identities are involved, and how are they authenticated?
3. Where is authorization enforced and audited?
4. How are secrets, certificates and keys issued, rotated and revoked?
5. How will detection, containment and recovery be tested?
