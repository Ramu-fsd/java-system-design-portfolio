# Multi-Region High Availability and DR

**Domain:** Business-critical cloud platform

## Business context
Maintain service continuity through AZ failures and recover from regional disruption with controlled traffic failover, data recovery and business reconciliation.

## Main components
- **Global Clients** — edge / platform / workload component.
- **Route 53 / Global Routing** — edge / platform / workload component.
- **WAF / Edge Controls** — edge / platform / workload component.
- **Primary Region Workloads** — edge / platform / workload component.
- **Primary Data Services** — data / storage component.
- **Replication / Backup** — edge / platform / workload component.
- **Recovery Region Workloads** — edge / platform / workload component.
- **Recovery Data Services** — data / storage component.
- **DR Control / Runbooks** — edge / platform / workload component.

## Architecture focus
Choose active-passive or active-active per business capability and data consistency. Financial writes require explicit ownership and conflict prevention; do not casually make two regions independently writable for the same ledger.

## Diagrams
- `diagrams/high-level-architecture.drawio`
- `diagrams/component-and-network-view.drawio`
- `mermaid/high-level-architecture.mmd`
- `mermaid/request-or-failure-flow.mmd`

## Documentation
- Architecture overview
- Network and connectivity
- Security and identity
- NFR, resilience and operations
- Architecture Decision Records

Reference design only. Confirm regional availability, product constraints, enterprise standards and actual workload requirements before implementation.
