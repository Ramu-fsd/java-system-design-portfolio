# Architecture and Design Considerations — Availability and Reliability

## Design considerations
1. Define an availability SLI from successful eligible requests, excluding documented client errors and planned maintenance only when the SLO policy permits.
2. Set service-level objectives (SLOs) and error budgets; do not equate infrastructure uptime with end-to-end user availability.
3. Use multi-AZ deployment, health checks, load balancing, graceful degradation, and dependency isolation where justified.
4. Model correlated failures: shared database, identity provider, DNS, network, secrets manager, and deployment pipeline.
5. Validate failover behavior with controlled game days and measure recovery, not merely instance replacement.

## Dependency analysis
For each dependency document criticality, timeout/deadline, failure modes, isolation mechanism, and recovery approach.

## Architecture decision prompts
- Which quality attribute is optimized?
- Which alternatives were considered?
- What are the cost, complexity, security, and operational trade-offs?
- What assumptions and capacity limits apply?
- What evidence would cause the decision to be revisited?

For OpenShift/ROSA on AWS, align pod replicas, requests/limits, probes, autoscaling, disruption budgets, topology spread, ingress, secrets, and telemetry. Validate downstream capacity before scaling pods.
