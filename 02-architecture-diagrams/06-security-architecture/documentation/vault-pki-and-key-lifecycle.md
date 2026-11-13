# Vault, PKI and Key Lifecycle

## Secrets
Use Vault or an approved secrets platform for runtime secrets and dynamic credentials. Authenticate workloads with platform identity; scope policies narrowly; audit access; avoid long-lived static credentials where possible.

## Certificates
Automate issuance, renewal, trust bundle distribution and revocation. Monitor expiry well ahead of time. Use overlapping CA/certificate validity windows during planned rotations.

## Encryption keys
Use approved KMS/HSM-backed services for key generation, wrapping, access control, rotation and audit. Separate key administrators from data administrators where required. Plan key backup and recovery according to policy.

## Rotation runbook
1. Identify consumers and dependencies.
2. Issue the new credential/certificate/key version.
3. Distribute securely and allow controlled overlap.
4. Verify all consumers have adopted the new version.
5. Revoke or disable the old version.
6. Confirm telemetry, rollback readiness and audit evidence.

Never store private keys or plaintext secrets in Git, container images, logs or Terraform state.
