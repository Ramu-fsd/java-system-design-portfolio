# Deployment and Operations — Payment Gateway Orchestration

## Reference deployment
- DNS and edge controls route traffic to approved ingress.
- API Gateway/WAF only where its governance and protection features are needed.
- Java services run as containers on ROSA/OpenShift on AWS.
- Database, Kafka and cache services follow platform standards.
- Jenkins builds, scans, tests and promotes immutable artifacts.
- Terraform provisions reviewed infrastructure; secrets are injected at runtime from Vault or an approved secrets platform.

## Observability
Monitor request rate, errors, latency, saturation, queue lag, pool utilization and business outcomes. Use structured PII-safe logs and distributed traces with correlation context.

## Runbooks
Cover dependency outage, queue backlog, database saturation, bad deployment, certificate expiry, reconciliation failure and regional recovery.

## Release safety
Use readiness/liveness probes, resource requests/limits, progressive rollout, compatible schema migrations and tested rollback.
