# Terraform Infrastructure as Code

An infrastructure provisioning architecture covering Terraform modules, remote state, locking, plan/apply approvals, policy checks, secrets handling and AWS resource lifecycle.

## Included assets
- `diagrams/high-level-deployment-architecture.drawio` — editable deployment topology.
- `diagrams/pipeline-and-runtime-flow.drawio` — editable delivery/runtime flow.
- `mermaid/high-level-deployment-architecture.mmd` — text-based architecture.
- `mermaid/deployment-or-release-flow.mmd` — sequence view.
- `documentation/` — overview, pipeline/deployment controls, security, NFRs, operations and ADRs.

## Architecture summary
A reviewed infrastructure change runs formatting, validation, linting, security and policy checks. Terraform initializes against a protected remote backend, creates a plan for review, then an approved pipeline applies it using scoped identity. State access is restricted, encrypted, versioned and audited.

## Key principle
Treat Terraform state as sensitive. Never commit state or credentials, avoid manual drift, scope provider permissions and separate plan review from production apply.
