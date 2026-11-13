# Observability and Operability

## Purpose
Make production behavior understandable and actionable through metrics, logs, traces, events, and operational procedures.

## Key architecture considerations
- Define SLIs and SLOs for critical journeys and publish service dashboards.
- Use structured logs with correlation/trace IDs; exclude secrets, credentials, and unnecessary personal data.
- Instrument distributed traces across synchronous calls and asynchronous message processing.
- Create actionable alerts based on user impact, SLO burn rate, and actionable symptoms.
- Document runbooks, ownership, escalation, deployment rollback, and incident communication.

## Real-world example
For Kafka consumers, monitor consumer lag, processing failures, retry/DLQ rates, rebalance frequency, and age of oldest unprocessed event—not just CPU.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
