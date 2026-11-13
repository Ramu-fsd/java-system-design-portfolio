# Reliability and Failure Handling — API Gateway and Backend for Frontend

## Failure scenarios
- Provider unavailable or slow.
- Network interruption after provider accepted a request but before response reached caller.
- Duplicate delivery, replay or consumer restart.
- Schema mismatch or malformed payload.
- Rate limiting, quota exhaustion or downstream overload.
- Partial file delivery or duplicate file arrival.
- Authentication, certificate or DNS failure.

## Required controls
- Set connection, read and end-to-end deadlines; propagate remaining time budget.
- Retry only transient failures, with bounded exponential backoff and jitter.
- Use circuit breakers and bulkheads where they protect shared dependencies.
- Use idempotency keys or deduplication for commands and event consumers.
- Quarantine poison messages/files; provide controlled replay and operator audit.
- Reconcile uncertain outcomes against the authoritative provider/system.
- Apply backpressure and load shedding rather than allowing unbounded queues.

## Financial integration caution
If a payment or other irreversible command times out after submission, do not assume it failed. Query status using the provider's correlation/reference before any resubmission; reconcile unresolved outcomes.
