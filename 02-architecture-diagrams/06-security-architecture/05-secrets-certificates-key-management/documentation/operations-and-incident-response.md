# Operations and Incident Response — Secrets, Certificates and Key Management

## Security telemetry
Collect authentication outcomes, authorization denials, privileged actions, API abuse signals, certificate lifecycle events, Vault audit events, policy violations, workload runtime alerts and relevant cloud control-plane events. Send normalized events to the approved SIEM (for example, Splunk).

## Alert design
Prioritize actionable signals: impossible travel or anomalous login, repeated authorization failures, unusual token issuance, secret access spikes, certificate expiry/revocation failures, unexpected egress and privileged role changes. Tune thresholds to reduce alert fatigue.

## Response playbook
1. Triage alert and establish scope, affected identities, workloads and data.
2. Preserve evidence and follow legal, privacy and regulatory procedures.
3. Contain: revoke tokens/credentials, isolate workloads, block indicators or disable compromised access.
4. Eradicate root cause: patch, rotate secrets/certificates/keys as appropriate, remove persistence.
5. Recover from trusted artifacts and validated configuration.
6. Reconcile business transactions and assess data integrity where relevant.
7. Record timeline, impact, decisions, notification obligations and corrective actions.

## Operational tests
- Run credential and certificate rotation drills.
- Test token revocation and compromised workload isolation.
- Validate backup/key recovery dependencies.
- Exercise SIEM alert routing and on-call escalation.
- Review access recertification and break-glass usage.
