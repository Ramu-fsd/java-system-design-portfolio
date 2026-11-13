# Resilience and Fault Tolerance

## Purpose
Keep critical business operations safe when dependencies slow down, fail, or return invalid responses.

## Key architecture considerations
- Set bounded connection, request, and transaction timeouts; avoid unbounded waits.
- Use retries only for transient failures, with backoff, jitter, retry budgets, and idempotency.
- Apply circuit breakers, bulkheads, concurrency limits, and queue bounds to isolate failures.
- Define fallback behavior explicitly; never fabricate a success for a failed financial operation.
- Use idempotency keys, deduplication, transactional outbox/inbox, and reconciliation for reliable workflows.

## Real-world example
If a payment request times out after submission, return an outcome-pending state and provide status lookup/reconciliation. Do not blindly submit a second payment.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
