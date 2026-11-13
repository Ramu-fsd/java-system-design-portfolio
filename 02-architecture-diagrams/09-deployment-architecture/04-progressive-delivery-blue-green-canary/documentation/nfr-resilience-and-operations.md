# NFR, Resilience and Operations — Progressive Delivery: Blue-Green and Canary

## Deployment NFRs
- Deployment lead time and frequency.
- Change failure rate and rollback/restore time.
- Service availability during rollout.
- Capacity headroom during surge or parallel deployment.
- Recovery behavior when registry, CI, GitOps controller or cluster API is unavailable.
- Auditability and reproducibility of deployment state.

## Runtime health
Define startup, readiness and liveness behavior separately. Readiness should indicate whether a pod can receive traffic; liveness should detect a process that needs restart. Avoid aggressive probes that amplify transient dependency failures.

## Operational metrics
Track pipeline duration, failure stage, artifact age, deployment frequency, rollout duration, unavailable replicas, restart count, HPA events, node pressure, image-pull failures, rollback count and post-release error/latency changes.

## Runbooks
Maintain procedures for failed rollout, bad image, secret/configuration error, certificate expiry, capacity exhaustion, GitOps drift, Terraform lock/state issue and cluster/platform outage.
