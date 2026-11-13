# Deployment NFR and Architecture Review Checklist

## NFR inputs
- [ ] Deployment frequency, lead time and maximum release window defined.
- [ ] Availability during deployment and surge capacity understood.
- [ ] Rollback/roll-forward decision time and recovery target agreed.
- [ ] CI, registry, cluster API and GitOps controller failure behavior documented.
- [ ] Artifact provenance and audit evidence retained.

## Runtime readiness
- [ ] Probes, graceful shutdown and resource requests/limits configured.
- [ ] HPA limits and downstream capacity constraints reviewed.
- [ ] Pod disruption and topology placement considered.
- [ ] Secrets/configuration and certificate rotation tested.

## Delivery governance
- [ ] Immutable artifact promotion and protected branches used.
- [ ] Quality, dependency, image and IaC checks are automated.
- [ ] Production approval and separation of duties are defined.
- [ ] Progressive rollout health gates and rollback runbook tested.

## Terraform
- [ ] Remote state is encrypted, locked, versioned and access-restricted.
- [ ] Plans are reviewed and applies use scoped identities.
- [ ] Drift detection and state recovery are documented.
