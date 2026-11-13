# Security, Privacy and Compliance

## Purpose
Make security and privacy measurable quality attributes across identity, data, APIs, infrastructure, and operations.

## Key architecture considerations
- Define authentication, authorization, service identity, least privilege, and privileged-access controls.
- Classify data and specify encryption in transit and at rest, key ownership, rotation, and secrets handling.
- Define audit-event completeness, tamper resistance, retention, access, and investigation requirements.
- Specify vulnerability remediation SLAs by severity and secure SDLC controls.
- Threat-model trust boundaries, public entry points, service-to-service calls, event streams, and administrative paths.

## Real-world example
Browser traffic commonly uses HTTPS and an OIDC/OAuth access token. mTLS is more appropriate for managed service-to-service or client-to-service connections where certificates can be provisioned and rotated reliably.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
