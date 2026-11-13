# Progressive Delivery: Blue-Green and Canary

A release strategy architecture comparing rolling, blue-green and canary deployment with traffic management, health gates, automated rollback and database compatibility.

## Included assets
- `diagrams/high-level-deployment-architecture.drawio` — editable deployment topology.
- `diagrams/pipeline-and-runtime-flow.drawio` — editable delivery/runtime flow.
- `mermaid/high-level-deployment-architecture.mmd` — text-based architecture.
- `mermaid/deployment-or-release-flow.mmd` — sequence view.
- `documentation/` — overview, pipeline/deployment controls, security, NFRs, operations and ADRs.

## Architecture summary
A candidate version is deployed alongside the stable version. Blue-green switches traffic after validation; canary exposes a controlled percentage to the candidate and expands only when health and business metrics meet thresholds. Rollback restores traffic to the stable version while preserving diagnostic evidence.

## Key principle
Application rollback is not automatically database rollback. Use expand-and-contract schema changes, backward-compatible APIs/events and explicit treatment of in-flight work.
