# Resilience Patterns, Timeouts and Failure Handling

## 1. Timeout budgets

Set an end-to-end deadline at the customer entry point and allocate smaller budgets to downstream calls. Avoid independent timeout values that exceed the parent request deadline.

Example only:
- Gateway deadline: 2.0 seconds.
- Payment service internal processing budget: 1.6 seconds.
- Ledger call budget: 900 ms.
- Optional enrichment: skipped if insufficient time remains.

Actual values require latency measurements and business journey SLOs. A timeout means the caller did not receive a response in time; it does not prove the remote operation did not commit.

## 2. Retry policy

Retry only failures that are plausibly transient and safe to retry.
- Exponential backoff with jitter.
- Bounded attempts and total retry deadline.
- Retry budgets to avoid amplifying overload.
- No retry for validation or authorization failures.
- Use the same idempotency key for a repeated transfer submission.
- Prefer asynchronous recovery for long-running workflows.

Retries at multiple layers multiply. If three layers each retry three times, a single request can generate many downstream attempts. Define one clear retry owner per interaction.

## 3. Circuit breaker

Use circuit breakers to stop repeated calls to an unhealthy dependency. Define:
- Failure and slow-call thresholds.
- Open-state duration.
- Half-open probe count.
- Fallback behavior, if safe.
- Metrics and alerting.

Do not use a fallback that invents financial state. A ledger outage should not be hidden by returning a fabricated success or stale balance.

## 4. Bulkheads and concurrency limits

Separate resource pools or concurrency limits for:
- Ledger posting.
- Read-only account queries.
- Notifications.
- Reporting and batch workloads.

This prevents a slow non-critical dependency from consuming all request threads or DB connections. Virtual threads do not eliminate the need for concurrency limits.

## 5. Graceful degradation

Potentially degradable:
- Optional profile enrichment.
- Non-critical notifications.
- Recommendations or analytics.
- Stale read cache where business rules explicitly permit it.

Not degradable by silently bypassing:
- Ledger atomicity.
- Authentication and authorization.
- Idempotency checks.
- Required audit records.
- Fraud/risk controls mandated for the transaction.

## 6. Queue and event resilience

- Use outbox publication to avoid a DB/Kafka dual-write gap.
- Expect duplicate messages and implement idempotent consumers.
- Apply bounded retry topics and DLQs with operational ownership.
- Preserve ordering where required by key design.
- Monitor oldest event age, not just record count.
- Reprocess only after poison-message diagnosis and business approval.

## 7. Failure-mode review

| Failure | Expected control |
|---|---|
| One pod crashes | Kubernetes reschedules; readiness removes unhealthy pod |
| One node / AZ fails | Multi-AZ placement and spare capacity |
| DB becomes slow | Pool limits, deadlines, bulkheads, alerting |
| Kafka consumer falls behind | Lag alert, bounded scaling, backpressure |
| Redis unavailable | Controlled cache bypass / fallback with DB protection |
| Identity provider unavailable | Defined token validation and session policy; no auth bypass |
| Region unavailable | Authorized DR declaration, fencing, recovery and reconciliation |
| API response lost after ledger commit | Query original transfer/idempotency reference; do not create a new transfer |

## 8. Design review questions

1. What happens if the caller times out after the ledger commit?
2. Can a retry create a second debit?
3. What prevents both regions from accepting writes?
4. How do we know the recovery database is consistent enough to promote?
5. How are Kafka offsets and duplicates handled after region switch?
6. Which dependencies are required before traffic is enabled?
7. How is failback performed without losing writes created in the recovery region?
8. Which business reconciliation proves recovery is complete?
