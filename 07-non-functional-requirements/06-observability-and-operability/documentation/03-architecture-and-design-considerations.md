# Architecture and Design Considerations — Observability and Operability

## Design considerations
1. Define SLIs and SLOs for critical journeys and publish service dashboards.
2. Use structured logs with correlation/trace IDs; exclude secrets, credentials, and unnecessary personal data.
3. Instrument distributed traces across synchronous calls and asynchronous message processing.
4. Create actionable alerts based on user impact, SLO burn rate, and actionable symptoms.
5. Document runbooks, ownership, escalation, deployment rollback, and incident communication.

## Dependency analysis
For each dependency document criticality, timeout/deadline, failure modes, isolation mechanism, and recovery approach.

## Architecture decision prompts
- Which quality attribute is optimized?
- Which alternatives were considered?
- What are the cost, complexity, security, and operational trade-offs?
- What assumptions and capacity limits apply?
- What evidence would cause the decision to be revisited?

For OpenShift/ROSA on AWS, align pod replicas, requests/limits, probes, autoscaling, disruption budgets, topology spread, ingress, secrets, and telemetry. Validate downstream capacity before scaling pods.
