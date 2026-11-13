# Architecture Overview — Polyglot Persistence Architecture

## Objective
A data-store selection and integration architecture using relational databases, key-value/document stores, caches and analytical stores based on access patterns and consistency needs.

## End-to-end flow
Services own their data stores and expose capabilities through APIs/events. PostgreSQL or Oracle supports relational transactions; DynamoDB supports access-pattern-driven key-value/document workloads; Redis accelerates suitable reads; Snowflake supports analytics. Replicas and caches are derived views, not competing sources of truth.

## Main building blocks
- Domain-owned operational services and authoritative stores.
- API/event integration and schema contract governance.
- Data ingestion, validation, transformation and serving layers.
- Metadata catalog, lineage, quality and policy enforcement.
- Observability, reconciliation and operational support.

## Design boundaries
Document producers, consumers, ownership, allowed access paths, consistency expectations, retention and failure behavior. Avoid coupling consumers to another service's private database schema.
