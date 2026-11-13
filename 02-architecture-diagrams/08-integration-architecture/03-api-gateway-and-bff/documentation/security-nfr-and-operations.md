# Security, NFR and Operations — API Gateway and Backend for Frontend

## Security
- Authenticate users and machine clients with the appropriate identity mechanism.
- Validate JWT signature, issuer, audience, expiry and allowed algorithms where bearer tokens are used.
- Enforce business and resource authorization in the owning service.
- Use TLS for transport; use mTLS for selected managed machine-to-machine paths where certificate lifecycle is supported.
- Store credentials in Vault or an approved secrets platform; rotate and audit access.
- Minimize sensitive payloads in logs; encrypt data and files at rest and in transit.

## NFR dimensions
- Throughput and burst profile by API, topic or file window.
- p95/p99 latency and end-to-end deadline.
- Availability and dependency failure behavior.
- Delivery semantics, ordering and duplicate tolerance.
- RPO/RTO, replay horizon and reconciliation time.
- Security event traceability and audit retention.

## Operations
Monitor request rate, latency, error rate, retry volume, circuit-breaker state, queue/consumer lag, DLQ count, schema rejects, file arrival/completion, certificate expiry and reconciliation breaks. Send actionable events to the approved observability/SIEM platform such as Splunk.

## Runbooks
Maintain provider outage, credential/certificate rotation, DLQ replay, stuck-file, rate-limit, duplicate-command and reconciliation playbooks.
