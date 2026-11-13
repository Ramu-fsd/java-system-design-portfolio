# Non-Functional Requirements (NFR) Architecture

## 1. Purpose and scope

This document defines an illustrative NFR architecture for an enterprise banking platform built with Java 21, Spring Boot, Kafka/Confluent, Redis, PostgreSQL/Oracle and OpenShift on AWS (ROSA).

It describes how the architecture should meet performance, scalability, availability, security, recoverability and operability expectations. It is a reference design, not a production commitment. Final targets require business risk assessment, regulatory review, workload evidence and non-production testing.

## 2. NFR design principles

- Start with measurable business journeys, not infrastructure metrics alone.
- Define SLIs and SLOs for customer-visible outcomes.
- Size for forecast peak plus an agreed safety margin; validate through representative tests.
- Scale stateless services horizontally; protect stateful dependencies from overload.
- Apply bounded concurrency, timeouts, bulkheads and backpressure.
- Preserve financial correctness under retries, timeouts and duplicate messages.
- Treat multi-AZ availability and multi-region disaster recovery as separate capabilities.
- Keep telemetry and capacity evidence available for operational decisions.

## 3. Workload journeys

| Journey | Key dependencies | Primary NFR concerns |
|---|---|---|
| Login / token validation | Identity provider, gateway | Authentication latency, availability, abuse protection |
| Account summary | Customer/account service, cache, database | Read latency, cache correctness, freshness |
| Fund transfer | Payment, ledger, database, outbox, Kafka | Atomicity, idempotency, durable response, audit |
| Transaction history | Read model, database, cache | Query latency, pagination, eventual consistency disclosure |
| Notifications | Kafka, notification provider | Backlog, delivery delay, retry isolation |

## 4. Reference architecture controls

### Edge and gateway
- Enforce request-size limits, per-client quotas, rate limits and burst controls.
- Set explicit connection, request and upstream timeouts.
- Propagate correlation and trace identifiers.
- Validate access tokens at the appropriate trust boundary; services still enforce business authorization.
- Reject overload early rather than allowing unbounded queues to exhaust downstream services.

### OpenShift on AWS (ROSA)
- Run stateless Spring Boot workloads across availability zones.
- Configure CPU/memory requests and limits based on measured profiles.
- Use HPA for suitable stateless services, with min/max replicas and stabilization behavior.
- Use readiness probes to remove unready pods from service; liveness probes should detect unrecoverable process states, not transient dependency outages.
- Configure graceful shutdown, termination grace periods, disruption budgets and topology spread constraints.
- Ensure cluster/node capacity can accommodate HPA scale-out and node failure scenarios.

### Java 21 and Spring Boot
- Measure CPU, heap, allocation rate, GC pauses, thread/virtual-thread behavior and request queueing.
- Virtual threads can simplify blocking I/O concurrency but do not create unlimited database connections or downstream capacity. Bound access to scarce resources.
- Use bounded executors where appropriate, connection pools with explicit maxima, request deadlines and cancellation.
- Avoid blocking operations in event-loop or reactive execution contexts.
- Tune JVM flags from profiling and load-test evidence; do not cargo-cult heap or GC settings.

### Database
- Treat the ledger write path as correctness-critical and ACID.
- Size connection pools across all replicas: total possible application connections must remain within the database connection budget.
- Use query plans, indexes, pagination, statement timeouts and lock-wait monitoring.
- Use replicas only for eligible read workloads with acceptable replication lag.
- Do not use Redis as the financial system of record.

### Kafka / Confluent
- Select keys to preserve required ordering while avoiding hot partitions.
- Monitor consumer lag, processing time, rebalance frequency, under-replicated partitions and broker health.
- Use bounded consumer concurrency and pause/backpressure strategies when dependencies are slow.
- Define retry topics and DLQ handling deliberately; retries must not create uncontrolled message amplification.
- Expect at-least-once delivery across database/Kafka boundaries; use an outbox and idempotent consumers.

### Redis
- Use cache-aside or another explicitly chosen pattern with TTL and invalidation rules.
- Set memory limits and eviction policy intentionally.
- Define behavior for cache outage and cold-cache load; prevent a cache failure from stampeding the database.
- Cache only data whose consistency and sensitivity requirements permit it.

## 5. Illustrative SLI/SLO candidates

The following values are examples for discussion only, not commitments or claims about a real bank.

| Journey / capability | Candidate SLI | Illustrative objective |
|---|---|---|
| Account summary API | Successful eligible requests within latency threshold | p95 under 300 ms |
| Transfer submission API | Durable acceptance response latency | p95 under 500 ms, excluding explicitly asynchronous downstream completion |
| Authentication | Successful token validation and identity-provider availability | 99.9% monthly availability target, subject to provider design |
| Transaction history | Query latency for defined page size | p95 under 500 ms |
| Kafka event processing | Consumer lag / event age | Business-defined freshness objective, e.g. under 60 seconds for selected events |
| Platform availability | Successful customer-facing requests | Candidate 99.9% monthly; critical journeys may require a higher target |

Define the measurement window, eligible traffic, exclusions, maintenance policy, dependencies and error-budget policy before adopting any objective. A latency objective must state payload size, page size, geographic location, cache state and load profile.

## 6. Capacity planning method

1. Forecast business volumes by journey and customer segment.
2. Convert daily volumes to average rates and model peak-hour concentration.
3. Apply peak/burst factors based on observed or forecast traffic.
4. Measure CPU-seconds, memory, DB calls, Kafka events and network bytes per transaction.
5. Estimate replicas and dependency capacity from measured throughput at the target utilization.
6. Include failure scenarios: one AZ unavailable, one node pool degraded, cache cold start, database failover and Kafka broker loss.
7. Load-test the complete critical path, not just an isolated service.
8. Reserve headroom for autoscaling delay, rolling deployment and uneven traffic.
9. Recalibrate using production telemetry and forecast changes.

A simplified estimate:

`Required replicas = ceil(peak requests per second / tested sustainable requests per pod)`

Then add explicit headroom and validate CPU, memory, downstream concurrency, and scale-up time. Sustainable pod throughput must be measured at the chosen latency/error SLO, not at maximum throughput.

## 7. Autoscaling strategy

- CPU-based HPA is a useful starting signal for CPU-bound services.
- For I/O-bound services, consider request concurrency, queue depth or custom metrics where reliable and supported.
- Kafka consumers may need lag-aware scaling, but partition count limits useful parallelism and rapid scale-up can trigger rebalances.
- Set minimum replicas for critical services to avoid cold-start latency.
- Set maximum replicas based on database, Kafka and downstream capacity—not merely cluster capacity.
- Use scale-up and scale-down stabilization to avoid oscillation.
- Validate that node autoscaling and pod scheduling can satisfy scale-out demand.

## 8. Overload and graceful degradation

- Apply per-dependency bulkheads and bounded queues.
- Fail fast when deadlines cannot be met.
- Use circuit breakers for remote dependencies where appropriate; define half-open behavior and avoid synchronized retries.
- Retry only transient failures, with exponential backoff, jitter, attempt limits and idempotency.
- Serve stale cache data only where business rules permit.
- Disable non-critical enrichment or optional features before compromising ledger correctness.
- Never report a transfer as failed solely because the response timed out after a possible ledger commit. Query by the same transfer ID/idempotency key.

## 9. Test strategy

| Test | What it proves |
|---|---|
| Baseline load | Expected throughput and latency under normal load |
| Peak load | SLO behavior at forecast peak |
| Stress | Breaking point and failure mode beyond expected peak |
| Spike | Response to sudden burst and scale-up delay |
| Soak | Memory leaks, connection leaks, gradual degradation |
| Dependency degradation | Behavior under slow DB, cache, identity or Kafka |
| AZ / node failure | Rescheduling, capacity and service continuity |
| Deployment test | Rolling update, readiness, graceful shutdown and rollback |
| Recovery test | Restore, replay, reconciliation and RTO/RPO evidence |

## 10. Operational dashboards

At minimum, create views for:
- Customer journey success rate, p50/p95/p99 latency and traffic.
- Service CPU, memory, heap, GC, thread counts, restarts and pod readiness.
- HPA desired/current replicas, pending pods and node capacity.
- Database active connections, pool wait time, query latency, locks, deadlocks and replication lag.
- Kafka consumer lag, event age, throughput, retries, DLQ volume and partition health.
- Redis hit ratio, latency, memory, evictions and connection saturation.
- Dependency error rate, timeout rate and circuit-breaker state.

## 11. Ownership and review

Each SLO must have a business owner and technical owner. Review SLO performance, error budgets, capacity forecasts, incidents and test evidence at a regular service review. Revisit assumptions after material product changes, traffic growth, architecture changes or provider changes.
