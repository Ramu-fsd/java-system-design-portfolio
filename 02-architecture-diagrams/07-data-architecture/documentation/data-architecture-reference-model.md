# Enterprise Data Architecture Reference Model

## Architecture layers
1. Source and systems of record: domain-owned OLTP applications and partner sources.
2. Integration: synchronous APIs, event streaming, CDC and managed file transfer.
3. Storage: operational databases, object storage, analytical warehouse/lakehouse and caches.
4. Processing: validation, transformation, enrichment, aggregation and feature generation.
5. Consumption: operational APIs, reporting, BI, regulatory extracts and ML.
6. Governance: catalog, lineage, data quality, classification, privacy, retention and access.
7. Operations: freshness, lag, reconciliation, cost, backup, recovery and incident response.

## Key distinction
A system of record is authoritative for a business fact. A replica, cache, event projection or warehouse table is a derived representation unless explicitly governed otherwise.
