# Microservices Design Review Checklist

## Domain and boundaries
- [ ] Services map to business capabilities / bounded contexts.
- [ ] Each service has a clear owner and responsibility.
- [ ] Aggregate boundaries and invariants are documented.
- [ ] No shared database schema or cross-service table writes.
- [ ] Service count is justified; avoid distributed monoliths.

## API and events
- [ ] API contracts are versioned and backward-compatible.
- [ ] Authentication and service authorization are defined.
- [ ] Timeouts, pagination, rate limits and error semantics are specified.
- [ ] Event names, keys, schemas and compatibility rules are documented.
- [ ] Ordering, duplicate delivery, retries and DLQ behavior are defined.

## Data and consistency
- [ ] Source of truth is explicit for every business entity.
- [ ] Read models and cache consistency are documented.
- [ ] Idempotency is durable for critical commands.
- [ ] Outbox/inbox or equivalent reliable messaging is designed.
- [ ] Reconciliation and repair processes exist for ambiguous outcomes.

## Resilience and NFRs
- [ ] End-to-end latency budget is allocated across dependencies.
- [ ] Retries use bounded attempts, backoff and jitter.
- [ ] Bulkheads and concurrency limits protect scarce dependencies.
- [ ] Circuit breakers and graceful degradation are appropriate.
- [ ] Capacity estimates include database, broker and downstream limits.
- [ ] Load, stress, spike, soak and dependency-failure tests are planned.

## Security and operations
- [ ] Threat model and data classification are completed.
- [ ] Least privilege, secrets and certificate lifecycle are covered.
- [ ] Logs mask credentials and sensitive business data.
- [ ] Metrics, traces, dashboards, alerts and runbooks are owned.
- [ ] Deployment, rollback, migration and DR procedures are tested.
- [ ] SLOs, RTO/RPO and operational ownership are agreed.
