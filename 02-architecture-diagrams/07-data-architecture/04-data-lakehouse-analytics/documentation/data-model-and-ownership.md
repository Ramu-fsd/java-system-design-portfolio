# Data Model and Ownership — Data Lakehouse and Analytics Architecture

## Ownership principles
- Assign one accountable domain owner to each critical data entity.
- Identify the authoritative system of record and permitted replicas.
- Define write ownership; consumers must not directly mutate another domain's tables.
- Publish stable APIs/events or governed data products instead of exposing internal schemas.

## Data contract
For each entity or event, document:
- Business meaning, owner, identifier and lifecycle.
- Required/optional fields, types, units, timestamps and time zone.
- Primary key, partition key and relationship semantics.
- Classification, PII/financial sensitivity and retention.
- Compatibility rules, versioning and deprecation policy.
- Quality checks, lineage and downstream consumers.

## Domain-specific considerations
Separate OLTP and analytics workloads. Define freshness, retention, schema evolution, data quality, cost controls and privacy policies for every curated data product.
