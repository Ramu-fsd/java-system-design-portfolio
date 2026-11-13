# 08 — Integration Architecture

A Solution Architect portfolio covering enterprise integration, banking payments, API gateway/BFF, event-driven integration, and legacy/hybrid connectivity.

## Case studies
- [Enterprise Integration Architecture](./01-enterprise-integration-architecture/README.md)
- [Banking Payment Integration](./02-banking-payment-integration/README.md)
- [API Gateway and Backend for Frontend](./03-api-gateway-and-bff/README.md)
- [Event-Driven Integration](./04-event-driven-integration/README.md)
- [Legacy and Hybrid Integration](./05-legacy-and-hybrid-integration/README.md)

## Portfolio guidance
- Open `.drawio` diagrams in diagrams.net to edit them.
- Preview `.mmd` files in GitHub or a Mermaid-compatible editor.
- Treat protocol choices, capacity figures and security controls as reference designs to validate with enterprise standards and workload evidence.
- These are architecture reference case studies, not runnable production integrations.

## Core principles
- Prefer explicit, versioned contracts and clear ownership.
- Use synchronous APIs for immediate request/response needs and asynchronous messaging for decoupling.
- Design retries, timeouts, idempotency, replay and reconciliation together.
- Secure every trust boundary and propagate correlation/trace context.
- Avoid shared-database integration and uncontrolled point-to-point coupling.
