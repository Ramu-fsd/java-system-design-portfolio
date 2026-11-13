# Architecture Overview — Legacy and Hybrid Integration

## Objective
A controlled integration architecture bridging legacy systems, mainframe or SOAP interfaces, managed file transfer, cloud workloads and partner networks.

## End-to-end integration flow
Legacy adapters isolate protocol and data-format differences. Managed connectivity and transfer controls secure the boundary. Canonical or anti-corruption layers translate legacy semantics into domain contracts. Modern services consume APIs or events without depending directly on legacy schemas.

## Integration building blocks
- Consumer/channel and provider/domain services.
- API gateway, ingress, adapter or orchestration layer as appropriate.
- REST/JSON, SOAP/XML, event streams or managed file transfer contracts.
- Identity provider, token validation, workload identity and TLS/mTLS.
- Correlation IDs, distributed tracing, audit and operational dashboards.

## Boundaries and ownership
Document the system of record, contract owner, consumer/provider responsibilities, data classification, trust boundary, timeout budget and failure semantics for every integration.
