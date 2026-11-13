# Data Architecture Review Checklist

## Ownership and modeling
- [ ] Each critical entity has an owner and authoritative source.
- [ ] Write ownership and service boundaries are explicit.
- [ ] Data contracts define identifiers, semantics, schema and compatibility.

## Integration and processing
- [ ] API, event, CDC and batch choices are justified.
- [ ] Kafka keys, partitioning, ordering and retention are documented.
- [ ] Idempotency, retry, DLQ, replay and reconciliation are designed.

## Storage and serving
- [ ] OLTP and analytics workloads are isolated.
- [ ] Database selection matches access patterns and consistency needs.
- [ ] Cache invalidation and stale-read behavior are explicit.

## Governance and security
- [ ] Classification, PII handling, encryption and access are defined.
- [ ] Catalog, lineage, quality and retention are addressed.
- [ ] Lower-environment data masking and deletion are covered.

## NFR and operations
- [ ] Volume, throughput, latency and freshness are quantified.
- [ ] Backup, restore, RPO/RTO and regional recovery are tested.
- [ ] Monitoring includes lag, freshness, quality, cost and reconciliation.
