# Measurable Requirements Catalogue — Resilience and Fault Tolerance

Targets are examples for design exercises only; obtain business and risk approval before adopting them.

| ID | Requirement | Example measure | Evidence |
|---|---|---|---|
| NFR-01 | Availability | Eligible successful requests / total eligible requests | SLO dashboard |
| NFR-02 | Performance | p95/p99 for named API under stated load | Load-test report |
| NFR-03 | Capacity | Peak TPS, concurrency, payload and growth | Capacity test |
| NFR-04 | Resilience | Bounded timeout and recovery behavior | Fault-injection test |
| NFR-05 | Security | Approved identity, access, encryption and audit controls | Security assessment |
| NFR-06 | Recovery | Approved RTO/RPO per capability | DR exercise |
| NFR-07 | Operability | Actionable alerts and runbooks | Readiness review |

## Topic-specific requirements
- Set bounded connection, request, and transaction timeouts; avoid unbounded waits.
- Use retries only for transient failures, with backoff, jitter, retry budgets, and idempotency.
- Apply circuit breakers, bulkheads, concurrency limits, and queue bounds to isolate failures.
- Define fallback behavior explicitly; never fabricate a success for a failed financial operation.
- Use idempotency keys, deduplication, transactional outbox/inbox, and reconciliation for reliable workflows.

Avoid vague words such as fast, secure, highly available, and scalable without measurable acceptance criteria.
