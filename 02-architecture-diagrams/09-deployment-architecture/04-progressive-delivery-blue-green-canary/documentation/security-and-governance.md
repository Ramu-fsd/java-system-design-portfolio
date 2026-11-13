# Security and Governance — Progressive Delivery: Blue-Green and Canary

## Identity and access
Use separate identities for CI, artifact publishing, cluster deployment and infrastructure provisioning. Scope permissions to the minimum required repository, namespace, account and environment. Use short-lived federation/credentials where supported.

## Secrets
Integrate with Vault or an approved secrets manager. Do not put secrets in source code, Docker build arguments, image layers, pipeline output, plain manifests or Terraform state. Mask sensitive output and audit secret access.

## Supply chain
Scan source and dependencies, scan images and IaC, generate SBOMs, verify artifact provenance/signatures where supported, and deploy only approved artifacts from trusted registries.

## Change governance
Require peer review, traceable change records and risk-based production approvals. Define emergency change handling and post-implementation review.

## Separation of duties
Where required, the person authoring a production change should not be the sole approver and executor of that change.
