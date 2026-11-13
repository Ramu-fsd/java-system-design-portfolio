# Resilience and Fault Tolerance Review Checklist

## Timeouts and retries
- [ ] Every network dependency has explicit connection and response timeouts.
- [ ] End-to-end deadlines are propagated or budgeted across hops.
- [ ] Retryable and non-retryable failures are classified.
- [ ] Retry attempts and total retry time are bounded.
- [ ] Backoff and jitter are configured.
- [ ] Retry multiplication across layers is prevented.
- [ ] Non-idempotent financial operations are not blindly retried.

## Isolation and protection
- [ ] Circuit breaker thresholds and state transitions are observable.
- [ ] Bulkheads isolate critical dependency/workload pools.
- [ ] Queues are bounded.
- [ ] Rate limits and load shedding are defined.
- [ ] Database and downstream capacity are protected during fallback.

## Degraded behavior
- [ ] Dependency criticality and fallback policy are documented.
- [ ] Fail-open/fail-closed decisions have business/security approval.
- [ ] Customer messaging distinguishes pending/unknown from failed.
- [ ] Payment outcomes can be queried and reconciled.
- [ ] Recovery and backlog-drain behavior are defined.

## Validation and operations
- [ ] Timeout, retry, breaker, and fallback metrics are monitored.
- [ ] Failure injection and chaos tests have blast-radius limits.
- [ ] Data correctness is validated during failures.
- [ ] Runbooks include abort, recovery, and escalation steps.
- [ ] Resilience tests are repeated after material architecture changes.
