# Security and privacy — Hospital bed and ICU management

## Security controls
- Authenticate callers using the enterprise identity provider.
- Authorize actions by role, resource ownership and business context.
- Validate and normalize all external input.
- Use TLS in transit and encryption at rest.
- Store secrets in a managed secret store; never commit credentials.
- Apply least-privilege access to databases, queues and cloud resources.
- Protect administrative operations with stronger authorization and audit.

## Data protection
Classify data before persistence. Minimize personal data, mask it in logs, define retention, and support approved deletion or archival workflows. Avoid logging tokens, credentials, payment details or sensitive personal data.

## Audit
Record actor, action, resource ID, timestamp, outcome and correlation ID. Make audit records tamper-resistant where the domain requires it.

## Domain cautions
Healthcare, banking, voting and trading systems require domain-specific regulatory, privacy, segregation-of-duty and audit analysis. This starter is not a compliance certification.
