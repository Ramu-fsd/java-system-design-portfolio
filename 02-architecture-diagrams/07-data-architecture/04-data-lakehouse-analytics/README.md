# Data Lakehouse and Analytics Architecture

An analytical architecture combining object storage, ingestion, raw/curated zones, transformation, catalog, warehouse/lakehouse query and governed BI/ML consumption.

## Included assets
- `diagrams/high-level-data-architecture.drawio` — editable system and data-boundary view.
- `diagrams/data-flow-and-component-view.drawio` — editable component/data-flow view.
- `mermaid/high-level-data-architecture.mmd` — text-based architecture.
- `mermaid/critical-data-flow.mmd` — sequence or data lifecycle flow.
- `documentation/` — overview, data model, governance, NFRs, operations and ADRs.

## Architecture summary
Batch files and streaming events land in a raw immutable zone on object storage. Validated transformations produce standardized and curated datasets. Catalog, lineage, quality checks and access policies govern data products. Snowflake or a lakehouse query engine serves analytical workloads independently from transactional systems.

## Key principle
Separate OLTP and analytics workloads. Define freshness, retention, schema evolution, data quality, cost controls and privacy policies for every curated data product.
