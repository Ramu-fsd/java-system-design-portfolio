# Zero Trust Security Architecture

A zero-trust reference model for hybrid cloud applications, applying explicit verification, least privilege, device/workload posture, segmentation and continuous monitoring.

## Included assets
- `diagrams/high-level-security-architecture.drawio` — editable context and trust-boundary view.
- `diagrams/security-control-and-trust-flow.drawio` — editable control and request-flow view.
- `mermaid/high-level-security-architecture.mmd` — text-based architecture.
- `mermaid/security-request-or-lifecycle-flow.mmd` — sequence/flow view.
- `documentation/` — overview, threat model, controls, operations and architecture decisions.

## Architecture summary
Every access request is evaluated using identity, device or workload posture, resource sensitivity, context and policy. Network location alone does not grant trust. East-west traffic is segmented, service identity is verified, and policy decisions are logged for continuous risk evaluation.

## Key principle
Zero trust is an operating model, not a product or a network diagram. Avoid assuming that internal traffic is trusted; apply identity-aware controls proportionate to risk.

## Review questions
1. What are the trust boundaries and protected assets?
2. Which identities are involved, and how are they authenticated?
3. Where is authorization enforced and audited?
4. How are secrets, certificates and keys issued, rotated and revoked?
5. How will detection, containment and recovery be tested?
