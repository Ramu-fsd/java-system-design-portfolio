# Architecture Overview — Enterprise Data Architecture

## Objective
A domain-oriented enterprise data architecture covering operational systems, data ownership, governance, integration, analytical platforms and data lifecycle.

## End-to-end flow
Business domains own their operational data and publish governed data products through APIs, events or CDC. A shared integration and governance layer manages contracts, catalog, lineage, quality and access. Analytical consumers use curated lakehouse/warehouse datasets rather than querying operational databases directly.

## Main building blocks
- Domain-owned operational services and authoritative stores.
- API/event integration and schema contract governance.
- Data ingestion, validation, transformation and serving layers.
- Metadata catalog, lineage, quality and policy enforcement.
- Observability, reconciliation and operational support.

## Design boundaries
Document producers, consumers, ownership, allowed access paths, consistency expectations, retention and failure behavior. Avoid coupling consumers to another service's private database schema.
