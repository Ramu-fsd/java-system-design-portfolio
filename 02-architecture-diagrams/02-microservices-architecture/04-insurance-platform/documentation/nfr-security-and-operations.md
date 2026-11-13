# NFR, Security and Operations — Insurance Platform

## 1. Non-functional requirements

Define measurable targets for each critical journey; values must be agreed with business owners and validated by tests.

| Dimension | Measure | Design consideration |
|---|---|---|
| Performance | p50/p95/p99 latency | End-to-end budget; avoid long synchronous chains |
| Throughput | Sustained and burst RPS/events | Load model, partitioning and dependency capacity |
| Availability | Successful eligible requests | SLOs, redundancy and dependency failure behavior |
| Scalability | Scale-out time and sustainable throughput | HPA plus database/broker/downstream guardrails |
| Consistency | State invariants and projection lag | Local ACID boundaries; explicit eventual consistency |
| Recoverability | RTO/RPO | Backup, replication, restore and failover exercises |
| Operability | MTTD/MTTR, alert quality | Dashboards, runbooks and on-call ownership |

## 2. Security

- OAuth2/OIDC for user identity; validate tokens and claims at trust boundaries.
- Enforce business authorization inside the owning service.
- Use workload identity and service-to-service mTLS where justified.
- Store secrets in approved secret management; rotate credentials and certificates.
- Apply least privilege to databases, Kafka topics, APIs and platform resources.
- Encrypt data in transit and at rest.
- Mask sensitive fields in logs, traces and metrics.
- Threat-model public APIs, partner integrations, event payloads and administrative paths.

## 3. Resilience

Domain failure scenarios to plan for: Policy/claim state inconsistency, duplicate claim submission, partner API outage, sensitive document exposure, long-running workflow timeout.

Use explicit timeouts, bounded retries with jitter, circuit breakers, bulkheads and durable idempotency. Do not use retries to conceal unknown business outcomes. Long-running workflows need timeout/expiry handling, compensation and manual-review paths.

## 4. Observability

- RED metrics for service APIs: rate, errors, duration.
- USE metrics for infrastructure: utilization, saturation, errors.
- Distributed traces across HTTP and messaging boundaries.
- Structured logs with request, correlation and trace identifiers.
- Business metrics for workflow age, pending state, compensation and exception queues.
- Alerts linked to runbooks and named service owners.

## 5. Deployment and operations

- Build immutable versioned images and promote through controlled environments.
- Use readiness/liveness probes, graceful shutdown and disruption budgets.
- Apply progressive rollout or canary where platform and risk permit.
- Make database migrations backward-compatible (expand/contract).
- Test rollback, dependency degradation, load, soak and recovery.
- Set service ownership, on-call rotation, SLO review and incident postmortems.

## 6. Production readiness questions

1. Can a command be safely retried after a timeout?
2. How is workflow state recovered after a pod or region failure?
3. What happens when Kafka is unavailable after a local database commit?
4. Can autoscaling overload a database or partner API?
5. How are poison messages and manual repairs handled?
6. Can an operator trace one business workflow without exposing sensitive data?
