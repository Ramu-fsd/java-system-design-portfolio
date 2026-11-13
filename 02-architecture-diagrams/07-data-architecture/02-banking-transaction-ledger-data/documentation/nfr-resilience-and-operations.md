# NFR, Resilience and Operations — Banking Transaction and Ledger Data Architecture

## NFR dimensions
- Throughput: peak and sustained records/transactions per second.
- Latency: ingestion, processing and query latency percentiles.
- Freshness: maximum acceptable age of derived data.
- Availability: service and data-product availability objectives.
- Durability: backup, replication and recovery expectations.
- Consistency: read/write guarantees and acceptable staleness.
- Recoverability: RPO, RTO, replay and reconciliation procedures.
- Cost: storage growth, compute utilization, retention and query spend.

## Operational signals
Monitor ingestion lag, consumer lag, failed records, schema rejects, duplicate rates, dead-letter volume, data freshness, quality-rule failures, storage growth, query latency and reconciliation breaks.

## Failure handling
Use bounded retries, quarantine/DLQ, replay controls, idempotent writes, checkpointing and reconciliation. Define who can replay data, how duplicates are prevented, and how downstream consumers are notified.

## Recovery
Test backup restoration, metadata/catalog recovery, key dependencies, cross-region replication where required, and rebuild of derived projections from authoritative sources.
