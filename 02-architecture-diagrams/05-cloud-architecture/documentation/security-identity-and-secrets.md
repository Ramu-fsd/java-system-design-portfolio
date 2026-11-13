# Cloud Security, Identity and Secrets Reference

## Identity
- Prefer federation and short-lived roles over long-lived access keys.
- Separate human, CI/CD and workload identities.
- Apply least privilege and permission boundaries.
- Validate JWT issuer, audience, expiry, scopes and claims; authorize at the service boundary.
- Use service identity and mTLS where the workload and platform support it.

## Secrets and cryptographic material
- Store credentials in an approved secret manager such as HashiCorp Vault or AWS Secrets Manager.
- Define rotation ownership, lease/TTL behavior, emergency revocation and audit.
- Use KMS-backed encryption where appropriate; define key ownership, policies, rotation and recovery.
- Do not bake secrets into images, source code, Terraform state or logs.

## Network and data protection
- Minimize public endpoints; use private connectivity where appropriate.
- Encrypt in transit and at rest.
- Classify data, mask/tokenize sensitive fields, and define retention/deletion.
- Log security-relevant activity without logging credentials or sensitive payloads.

## Runtime and supply chain
- Scan source, dependencies, containers and IaC.
- Pin and verify base images and artifacts.
- Apply admission controls, image provenance and runtime least privilege.
- Patch nodes, operators, runtimes and application dependencies under a defined process.
