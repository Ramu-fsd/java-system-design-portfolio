# 09 — Resilience and Fault Tolerance

This module covers the patterns that keep distributed applications stable when dependencies slow down, fail, or recover. Banking examples focus on protecting critical payment and account journeys without creating duplicate financial effects or amplifying an outage.

## Learning objectives

- Design timeouts and deadlines across service boundaries.
- Apply bounded retries with exponential backoff and jitter.
- Use circuit breakers, bulkheads, and rate limits appropriately.
- Design graceful degradation and load shedding.
- Handle partial failures and uncertain outcomes safely.
- Understand resilience patterns in Spring Boot and distributed platforms.
- Test failure behavior through fault injection and chaos experiments.

## 1. Partial failure is normal

In a distributed system, one service may be healthy while a dependency is slow or unavailable. A request can fail at:
- DNS resolution or connection establishment.
- TLS handshake.
- Load balancer or API gateway.
- Application thread/executor queue.
- Database connection pool or query.
- Kafka producer, broker, or consumer.
- External payment rail or third-party API.

A timeout does not prove that a remote operation did not happen. For financial commands, the result may be unknown and must be reconciled before resubmission.

## 2. Timeouts and deadlines

Every network call should have an explicit timeout. Avoid infinite waits.

Define:
- Connection timeout.
- Response/read timeout.
- Overall request deadline.
- Per-hop timeout budget.
- Cancellation behavior when the caller's deadline expires.

Example budget:
- API edge budget: 1,000 ms.
- Service processing budget: 800 ms.
- Downstream call budget: 300 ms.
- Remaining time reserved for validation, persistence, and response.

These values are illustrative. A downstream timeout should fit inside the caller's remaining deadline. Do not give every hop the full original timeout, which can make the end-to-end request exceed its SLO.

## 3. Retry with backoff and jitter

Retries are useful for transient failures, but can amplify load during an outage.

Recommended principles:
- Retry only failures classified as transient.
- Use a bounded attempt count and total retry deadline.
- Apply exponential backoff.
- Add jitter to avoid synchronized retry bursts.
- Respect `Retry-After` where applicable.
- Do not retry non-idempotent operations unless a safe idempotency mechanism exists.
- Ensure only one layer owns retries where possible; retries at multiple layers multiply attempts.

Illustrative schedule:
- Attempt 1: immediately.
- Retry 1: after about 100 ms.
- Retry 2: after about 200 ms.
- Retry 3: after about 400 ms.
- Add random jitter and stop at the configured deadline.

Do not blindly retry payment submission after a timeout. Use a stable idempotency/reference key and query or reconcile the external outcome.

## 4. Circuit breaker

A circuit breaker prevents repeated calls to a dependency that is likely failing.

States:
- **Closed:** requests flow; failures are measured.
- **Open:** calls are rejected quickly for a configured period.
- **Half-open:** a limited number of trial calls determine whether recovery has occurred.

Configure:
- Failure-rate or slow-call threshold.
- Minimum number of calls before evaluation.
- Open-state wait duration.
- Half-open permitted calls.
- Exceptions/results counted as failures.
- Metrics and operational visibility.

A circuit breaker is not a replacement for timeouts. Without timeouts, a call can remain stuck while the breaker waits for outcomes.

## 5. Bulkhead isolation

Bulkheads prevent one failing dependency or workload from consuming all application resources.

Examples:
- Separate concurrency limits for payment rail and notification calls.
- Dedicated bounded executors for distinct workload classes.
- Separate connection pools where operationally justified.
- Per-tenant or per-client concurrency limits.

Avoid unbounded queues. A queue that grows without limit can turn overload into memory exhaustion and extreme latency.

## 6. Rate limiting and load shedding

Rate limiting protects services and dependencies from excessive demand.

Common algorithms:
- Fixed window.
- Sliding window.
- Token bucket.
- Leaky bucket.

Apply limits at appropriate boundaries:
- Per API client.
- Per customer or account where business rules require it.
- Per tenant.
- Per dependency.
- Per operation class.

Load shedding rejects lower-priority or excess work before the system becomes unstable. Return a clear, documented response such as HTTP 429 or 503, with retry guidance where appropriate.

Do not rate-limit in a way that violates contractual fairness, payment rules, or critical customer obligations.

## 7. Graceful degradation

When a non-critical dependency fails, preserve the most important user journeys where safe.

Examples:
- Notification provider outage: accept and persist the payment; retry notification asynchronously.
- Recommendation service outage: omit recommendations rather than fail account access.
- Analytics outage: buffer or defer analytics events.
- Risk decision dependency outage: follow the bank's approved fail-open/fail-closed policy; do not invent a default for financial risk controls.

For each dependency, define:
- Criticality.
- Timeout.
- Fallback behavior.
- Data freshness implications.
- Customer messaging.
- Recovery and reconciliation process.

## 8. Retry, circuit breaker, and bulkhead together

These patterns solve different problems:
- Timeout bounds waiting.
- Retry handles selected transient failures.
- Circuit breaker stops repeated calls to a failing dependency.
- Bulkhead limits resource consumption.
- Rate limiter controls incoming demand.
- Fallback preserves a safe subset of functionality.

They should be configured as one coherent policy. A retry policy that continues after the circuit opens, or retries at several nested layers, can defeat the intended protection.

## 9. Spring Boot implementation considerations

Common implementation options include:
- HTTP client connection/read/call timeouts.
- Resilience4j circuit breaker, retry, bulkhead, and rate limiter.
- Spring Boot Actuator metrics and health indicators.
- Micrometer metrics and distributed tracing.
- Bounded executor configuration.
- Connection-pool limits for JDBC and HTTP clients.

Configuration must be tested against the actual client and library versions. Avoid copying sample thresholds into production without measuring traffic and dependency behavior.

Illustrative Resilience4j configuration concepts:

```yaml
resilience4j:
  circuitbreaker:
    instances:
      paymentRail:
        slidingWindowSize: 20
        minimumNumberOfCalls: 10
        failureRateThreshold: 50
        waitDurationInOpenState: 10s
  retry:
    instances:
      referenceLookup:
        maxAttempts: 3
        waitDuration: 200ms
```

This is a starting example only. A real configuration must define exception predicates, slow-call thresholds, jitter, time budgets, and operation-specific safety.

## 10. Banking failure scenarios

| Failure | Unsafe behavior | Safer design |
|---|---|---|
| Payment rail times out | Submit a new payment immediately | Mark outcome unknown; query/reconcile using stable reference |
| Notification service down | Roll back accepted payment | Persist notification intent and retry asynchronously |
| Database pool exhausted | Allow unbounded request queue | Bound concurrency, reject/degrade, investigate pool/query pressure |
| Kafka unavailable | Commit business state but silently drop event | Transactional outbox and monitored publisher recovery |
| Risk service unavailable | Automatically approve without policy | Apply approved fail-open/fail-closed business policy |
| Redis unavailable | Flood database with unlimited fallback | Bounded fallback, rate limits, database protection |

## 11. Observability for resilience

Monitor:
- Request rate, latency percentiles, and error rate.
- Timeout and retry counts.
- Circuit breaker state transitions.
- Bulkhead rejections and queue depth.
- Rate-limit decisions.
- Connection-pool saturation.
- Dependency availability and latency.
- Fallback usage and degraded-mode duration.
- Unknown payment outcomes and reconciliation backlog.

Alert on customer/business symptoms, not only infrastructure CPU or memory.

## 12. Failure testing and chaos engineering

Test:
- Dependency latency injection.
- Connection resets and DNS failures.
- Database connection exhaustion.
- Kafka broker or consumer interruption.
- Redis failover and cache loss.
- Pod termination during in-flight work.
- Availability-zone disruption.
- Slow downstream response and retry amplification.

Start in a controlled environment with clear hypotheses, blast-radius limits, abort conditions, and recovery steps. Validate data correctness and business workflow outcomes, not just whether pods restart.

## 13. Architect-level interview questions

1. What is the difference between timeout, retry, and circuit breaker?
2. How do you choose an end-to-end timeout budget?
3. Why can retries make an outage worse?
4. Explain exponential backoff and jitter.
5. How does a circuit breaker transition between states?
6. What is a bulkhead and where would you apply it?
7. How do you protect a database when Redis is unavailable?
8. How should a payment service handle an external timeout?
9. What is graceful degradation? Give banking examples.
10. How do you test resilience before production?
11. How do you avoid retry multiplication across service layers?
12. How do you decide fail-open vs fail-closed for risk controls?

## Suggested hands-on deliverables

- `timeout-and-retry-policy.md`
- `resilience4j-configuration-examples.yml`
- `dependency-failure-matrix.md`
- `graceful-degradation-policy.md`
- `chaos-test-plan.md`
- `resilience-review-checklist.md`

## Next module

`10-security-and-zero-trust-architecture` — identity, OAuth2/OIDC, JWT, mTLS, service-to-service authorization, secrets, threat modelling, and API security.
