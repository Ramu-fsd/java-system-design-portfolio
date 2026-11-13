# Availability and Reliability

## Purpose
Design services to meet explicit uptime objectives, reduce single points of failure, and recover safely from component failures.

## Key architecture considerations
- Define an availability SLI from successful eligible requests, excluding documented client errors and planned maintenance only when the SLO policy permits.
- Set service-level objectives (SLOs) and error budgets; do not equate infrastructure uptime with end-to-end user availability.
- Use multi-AZ deployment, health checks, load balancing, graceful degradation, and dependency isolation where justified.
- Model correlated failures: shared database, identity provider, DNS, network, secrets manager, and deployment pipeline.
- Validate failover behavior with controlled game days and measure recovery, not merely instance replacement.

## Real-world example
For a funds-transfer API, define availability for the complete customer operation, including authentication and durable transaction acceptance. If a non-critical beneficiary-enrichment service fails, allow a safe degraded response rather than failing the transfer.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
