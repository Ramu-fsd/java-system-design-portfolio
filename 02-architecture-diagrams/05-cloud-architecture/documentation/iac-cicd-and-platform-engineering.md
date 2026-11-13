# Infrastructure as Code, CI/CD and Platform Engineering

## Terraform workflow
1. Format, validate and lint configuration.
2. Run policy and security scans.
3. Generate a plan and publish it for review.
4. Require approvals for production and shared-network changes.
5. Apply from a controlled runner using short-lived identity.
6. Record state securely with locking, encryption and restricted access.
7. Detect drift and reconcile through reviewed changes.

## Application delivery
- Build immutable Java application artifacts and container images.
- Run unit, integration, contract, SAST, dependency and image scans.
- Sign or attest artifacts where supported.
- Promote the same artifact through environments.
- Deploy to ROSA using approved pipelines and deployment strategies.
- Verify health, metrics and business smoke tests; rollback or roll forward safely.

## Platform engineering
Provide paved roads for service templates, observability, secrets, ingress, certificates, deployment, autoscaling, policy and support. Define platform product ownership and service-level expectations.

## Operational controls
Separate build identity from runtime identity, restrict production access, protect Terraform state, review privileged pipeline changes and retain deployment evidence.
