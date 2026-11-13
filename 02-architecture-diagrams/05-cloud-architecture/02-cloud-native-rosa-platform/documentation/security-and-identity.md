# Security and Identity Design

- Federate human access; use short-lived roles for automation and workloads.
- Apply least privilege, separation of duties and privileged-access auditing.
- Validate JWT issuer, audience, expiry and scopes; enforce business authorization inside services.
- Use TLS for all network paths and mTLS for approved workload-to-workload identity.
- Manage secrets and certificates through Vault or approved managed services.
- Encrypt data at rest using controlled KMS keys and explicit key policies.
- Minimize sensitive data in logs, traces, queues and object storage.
- Scan source, dependencies, images and Terraform; protect build provenance and deployment credentials.
- Define incident procedures for credential compromise, key revocation and certificate expiry.
