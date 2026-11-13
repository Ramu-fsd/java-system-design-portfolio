# Pipeline and Deployment Strategy — ROSA and OpenShift Deployment Architecture

## Delivery stages
1. Pull request validation: compile, unit tests, formatting and code review.
2. Quality gates: integration tests, coverage policy, SAST, dependency and license checks.
3. Supply-chain checks: IaC scan, image scan, SBOM and artifact provenance/signature where supported.
4. Build: create versioned immutable artifact/image.
5. Publish: push to approved artifact/image repository.
6. Release: update environment-specific deployment reference and obtain required approval.
7. Deploy: apply manifest/Helm/Kustomize or approved platform deployment mechanism.
8. Verify: readiness, smoke, synthetic and business health checks.
9. Observe: monitor service and business indicators through the agreed bake period.
10. Roll back or roll forward using a documented decision path.

## Strategy-specific considerations
This case study targets ROSA/OpenShift on AWS, not EKS. Distinguish OpenShift Route, Kubernetes Service, router/ingress and AWS load balancer responsibilities for the chosen cluster configuration.

## Controls
- Pin dependencies and base images; avoid `latest` for production.
- Use protected branches, peer review and least-privilege pipeline identities.
- Keep environment-specific configuration outside the artifact.
- Record artifact digest, source commit, approver, deployment target and result.
