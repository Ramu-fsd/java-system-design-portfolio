# Jenkins, Bitbucket and GitOps Reference

## CI responsibilities
Jenkins can orchestrate checkout, compile, unit/integration tests, SAST, SCA, IaC/image scanning, SBOM generation, signing and artifact publication.

## CD / GitOps responsibilities
A deployment repository stores desired manifests/Helm/Kustomize configuration. A GitOps controller reconciles approved changes into the target cluster and reports drift/health. Jenkins may initiate or approve a change, but avoid competing controllers that both mutate the same resources.

## Controls
Use protected branches, short-lived credentials, scoped service identities, immutable image digests, signed artifacts where supported, environment approvals and auditable promotion. Never print secrets in pipeline logs.
