# Enterprise Deployment Architecture

An enterprise deployment reference architecture defining environments, network zones, runtime placement, release controls, configuration, promotion and operational ownership.

## Included assets
- `diagrams/high-level-deployment-architecture.drawio` — editable deployment topology.
- `diagrams/pipeline-and-runtime-flow.drawio` — editable delivery/runtime flow.
- `mermaid/high-level-deployment-architecture.mmd` — text-based architecture.
- `mermaid/deployment-or-release-flow.mmd` — sequence view.
- `documentation/` — overview, pipeline/deployment controls, security, NFRs, operations and ADRs.

## Architecture summary
Source changes move through review and CI validation into versioned, immutable artifacts. Approved artifacts are promoted across environments using environment-specific configuration and policy gates. Runtime deployment targets are selected by workload needs, with controlled ingress, secrets, observability and rollback.

## Key principle
Promote the same immutable artifact across environments. Separate build-time configuration from runtime configuration, and make deployment ownership, approvals and rollback explicit.
