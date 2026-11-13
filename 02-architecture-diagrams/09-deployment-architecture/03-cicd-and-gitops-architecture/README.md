# CI/CD and GitOps Architecture

A delivery architecture using Bitbucket, Jenkins, artifact/image repositories, quality and security gates, environment promotion and GitOps reconciliation.

## Included assets
- `diagrams/high-level-deployment-architecture.drawio` — editable deployment topology.
- `diagrams/pipeline-and-runtime-flow.drawio` — editable delivery/runtime flow.
- `mermaid/high-level-deployment-architecture.mmd` — text-based architecture.
- `mermaid/deployment-or-release-flow.mmd` — sequence view.
- `documentation/` — overview, pipeline/deployment controls, security, NFRs, operations and ADRs.

## Architecture summary
A pull request triggers CI tests, SAST, dependency checks, IaC scanning, image build and SBOM/signing steps. Immutable artifacts are published. A release change updates the deployment repository; an approved GitOps controller reconciles desired state into the target cluster. Jenkins can orchestrate build/release stages while GitOps owns continuous desired-state reconciliation.

## Key principle
Separate CI from CD responsibilities, protect production promotion, avoid mutable image tags and ensure secrets never appear in pipeline logs or source-controlled manifests.
