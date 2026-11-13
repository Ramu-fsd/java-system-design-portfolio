# Solution Architect Review Checklist — Resilience and Fault Tolerance

- [ ] Business journey and criticality documented.
- [ ] NFR statements measurable and testable.
- [ ] Workload, data volume, peak, burst, and growth assumptions recorded.
- [ ] Measurement boundary and dependency map clear.
- [ ] Failure modes and degraded behavior documented.
- [ ] Security, privacy, audit, and data correctness reviewed.
- [ ] Recovery paths and operational ownership defined.
- [ ] Test evidence demonstrates agreed targets.
- [ ] Residual risks and exceptions have named approvers.

## Topic prompts
- Set bounded connection, request, and transaction timeouts; avoid unbounded waits.
- Use retries only for transient failures, with backoff, jitter, retry budgets, and idempotency.
- Apply circuit breakers, bulkheads, concurrency limits, and queue bounds to isolate failures.
- Define fallback behavior explicitly; never fabricate a success for a failed financial operation.
- Use idempotency keys, deduplication, transactional outbox/inbox, and reconciliation for reliable workflows.
