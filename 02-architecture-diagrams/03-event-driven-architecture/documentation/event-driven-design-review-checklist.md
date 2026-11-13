# Event-Driven Architecture Design Review Checklist

## Domain and boundaries
- [ ] Events describe facts that have occurred.
- [ ] Event ownership and topic ownership are explicit.
- [ ] Aggregate identity and ordering requirements are defined.
- [ ] Consumers are independently deployable and do not share write access to another service's database.

## Reliability
- [ ] DB-to-broker dual-write risk is addressed with outbox/CDC.
- [ ] Consumers are idempotent and offset commits follow durable processing.
- [ ] Retry, backoff, DLQ, replay, and reconciliation are defined.
- [ ] Duplicate, delayed, and out-of-order events are handled.
- [ ] External side effects have their own idempotency strategy.

## Contracts and governance
- [ ] Schema compatibility policy and registry ownership are defined.
- [ ] Event versioning and deprecation plan are documented.
- [ ] PII classification and retention are approved.
- [ ] Consumer inventory and impact analysis are available.

## Platform and operations
- [ ] Partition key and partition count are justified.
- [ ] Replication, acknowledgements, min ISR, retention, and quotas are configured.
- [ ] Consumer lag, DLQ, processing latency, and end-to-end SLOs are monitored.
- [ ] Trace/correlation context crosses asynchronous boundaries.
- [ ] Capacity, DR, replay, and incident runbooks are tested.

## Security
- [ ] Authentication, TLS/mTLS, ACLs, and least privilege are applied.
- [ ] Secrets are managed and rotated.
- [ ] Sensitive payload fields are minimized and protected.
