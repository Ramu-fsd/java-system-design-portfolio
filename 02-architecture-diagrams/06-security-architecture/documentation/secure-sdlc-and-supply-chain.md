# Secure SDLC and Software Supply Chain

## Pipeline controls
- Secret scanning and pre-commit checks.
- SAST, dependency/SCA and license policy checks.
- IaC scanning and policy-as-code.
- Container image scanning, base-image provenance and SBOM generation.
- Artifact signing and verification before deployment.
- Protected branches, peer review and separation of duties.
- Environment-specific approvals and auditable promotion.

## Runtime controls
Apply least-privilege service accounts, read-only filesystems where practical, resource limits, network policies, admission controls and patch SLAs. Avoid embedding credentials in build arguments or image layers.

## Vulnerability management
Prioritize exploitable vulnerabilities by asset criticality, exposure, exploitability and compensating controls. Record remediation owner, due date, exception approval and evidence.
