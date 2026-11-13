# API Gateway and Backend for Frontend

An API edge architecture covering ingress, authentication, routing, throttling, API lifecycle, versioning and experience-specific backend aggregation.

## Included assets
- `diagrams/high-level-integration-architecture.drawio` — editable context and integration-boundary view.
- `diagrams/component-and-message-flow.drawio` — editable component and interaction view.
- `mermaid/high-level-integration-architecture.mmd` — text-based architecture.
- `mermaid/critical-integration-flow.mmd` — sequence view.
- `documentation/` — overview, contracts, failure handling, security/NFRs and ADRs.

## Architecture summary
Clients reach the API edge over HTTPS. WAF and gateway policies handle edge protection, token validation, quotas and routing. A BFF can aggregate or tailor responses for a web/mobile experience, while domain services retain business ownership and authorization. Internal service calls use workload identity.

## Key principle
An API gateway is not a substitute for domain authorization. Use a BFF only when client-specific orchestration or payload shaping justifies the extra hop and ownership.
