# Architecture and Design Considerations — Resilience and Fault Tolerance

## Design considerations
1. Set bounded connection, request, and transaction timeouts; avoid unbounded waits.
2. Use retries only for transient failures, with backoff, jitter, retry budgets, and idempotency.
3. Apply circuit breakers, bulkheads, concurrency limits, and queue bounds to isolate failures.
4. Define fallback behavior explicitly; never fabricate a success for a failed financial operation.
5. Use idempotency keys, deduplication, transactional outbox/inbox, and reconciliation for reliable workflows.

## Dependency analysis
For each dependency document criticality, timeout/deadline, failure modes, isolation mechanism, and recovery approach.

## Architecture decision prompts
- Which quality attribute is optimized?
- Which alternatives were considered?
- What are the cost, complexity, security, and operational trade-offs?
- What assumptions and capacity limits apply?
- What evidence would cause the decision to be revisited?

For OpenShift/ROSA on AWS, align pod replicas, requests/limits, probes, autoscaling, disruption budgets, topology spread, ingress, secrets, and telemetry. Validate downstream capacity before scaling pods.
