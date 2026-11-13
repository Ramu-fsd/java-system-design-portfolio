# 09 — Deployment Architecture

A Solution Architect portfolio covering enterprise deployment topology, ROSA/OpenShift, CI/CD and GitOps, progressive delivery, and Terraform infrastructure as code.

## Case studies
- [Enterprise Deployment Architecture](./01-enterprise-deployment-architecture/README.md)
- [ROSA and OpenShift Deployment Architecture](./02-rosa-openshift-deployment/README.md)
- [CI/CD and GitOps Architecture](./03-cicd-and-gitops-architecture/README.md)
- [Progressive Delivery: Blue-Green and Canary](./04-progressive-delivery-blue-green-canary/README.md)
- [Terraform Infrastructure as Code](./05-terraform-infrastructure-as-code/README.md)

## Portfolio guidance
- Open `.drawio` files in diagrams.net to edit them.
- Preview `.mmd` files in GitHub or a Mermaid-compatible editor.
- These are architecture reference case studies, not production-ready pipelines, Terraform modules or cluster manifests.
- Validate platform capabilities, security policies, deployment constraints and recovery procedures in the target environment.

## Core principles
- Build immutable artifacts once and promote them across environments.
- Keep secrets out of Git, images, logs and Terraform state.
- Separate CI validation, release approval and runtime reconciliation.
- Design health gates, rollback and database compatibility before release.
- Treat platform capacity, deployment safety and operational ownership as architecture concerns.
