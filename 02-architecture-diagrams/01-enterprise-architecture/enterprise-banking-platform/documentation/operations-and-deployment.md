# Operations and Deployment

## Deployment topology

- Deploy stateless Spring Boot services across multiple availability zones in private subnets on ROSA.
- Use Kubernetes Deployments, Services, readiness/liveness/startup probes, resource requests/limits and PodDisruptionBudgets.
- Use HPA for stateless workloads; consider Kafka consumer lag and queue depth as additional scaling signals.
- Keep databases and stateful infrastructure on supported managed or separately operated platforms where appropriate.
- Use separate environments and accounts for development, test, staging and production.

## CI/CD pipeline

1. Commit and pull request in Bitbucket.
2. Compile and run unit tests with Maven.
3. Run static analysis, dependency and container image scans.
4. Build immutable container image and publish to approved registry.
5. Run integration, contract and security tests.
6. Deploy to non-production OpenShift namespace.
7. Run smoke tests and policy checks.
8. Promote the same image digest through approval-controlled environments.
9. Use rolling or canary deployment with automated health gates.
10. Retain rollback capability and deployment audit evidence.

## Operational dashboards

- API request rate, error rate and latency percentiles.
- Transfer acceptance, posting, rejection and reversal rates.
- Ledger transaction latency and database lock / connection saturation.
- Kafka consumer lag, under-replicated partitions and failed deliveries.
- Redis hit ratio, evictions and latency.
- JVM heap, GC pause, thread / virtual-thread behavior and CPU.
- Pod restarts, throttling, pending pods and HPA activity.
- Dependency availability and SLO burn rate.

## Recovery

Define backup consistency, point-in-time recovery, replication, failover authority, DNS changes, secrets/certificate availability and reconciliation procedures. Test restore and failover regularly; a configured backup is not proof of recoverability.
