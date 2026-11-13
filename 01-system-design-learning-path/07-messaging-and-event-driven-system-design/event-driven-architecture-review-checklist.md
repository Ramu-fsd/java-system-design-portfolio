# Messaging and Event-Driven Architecture Review Checklist

## Event contracts
- [ ] Commands and events are clearly distinguished.
- [ ] Event identity, type, version, timestamps, and correlation metadata exist.
- [ ] Payloads are minimal and do not expose secrets or unnecessary personal data.
- [ ] Schema compatibility is checked in CI.
- [ ] Topic ownership, classification, and retention are documented.

## Kafka design
- [ ] Topic and partition strategy reflects throughput and ordering requirements.
- [ ] Message key matches the business ordering boundary.
- [ ] Key skew and hot partitions are tested.
- [ ] Replication, ISR, retention, and broker capacity are reviewed.
- [ ] Consumer parallelism and rebalance behavior are understood.

## Correctness
- [ ] Delivery semantics are stated accurately.
- [ ] External side effects are idempotent or reconciled.
- [ ] Outbox writes are atomic with business state changes.
- [ ] Consumer deduplication is atomic with local business effects.
- [ ] Retry policy is bounded and failure classes are defined.
- [ ] DLQ replay is audited and duplicate-safe.
- [ ] Ordering and out-of-order event behavior are documented.

## Operations and security
- [ ] Producer, broker, and consumer metrics are monitored.
- [ ] Consumer lag and outbox backlog alerts exist.
- [ ] DLQ growth and oldest-message age are visible.
- [ ] TLS, ACLs, service identity, and least privilege are enforced.
- [ ] Sensitive data and retention requirements are reviewed.
- [ ] End-to-end business processing and reconciliation are observable.
