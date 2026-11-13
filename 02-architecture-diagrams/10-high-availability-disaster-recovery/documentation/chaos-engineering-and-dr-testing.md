# Chaos Engineering and DR Testing

## Safe experimentation
Define hypothesis, scope, blast radius, steady-state metrics, abort criteria, owner and communications. Start in non-production or tightly controlled production experiments.

## Useful experiments
- Kill a pod or worker node.
- Add latency or packet loss to a dependency.
- Exhaust a bounded connection pool in a test environment.
- Disable a noncritical downstream integration.
- Simulate broker lag or consumer restart.
- Test DNS/identity/certificate dependency failure.
- Restore a database backup and replay events.

## DR exercises
Run tabletop, component, zone, regional failover, failback and full restore tests. Capture actual RTO/RPO, data integrity, operator decisions, customer/business impact and remediation.

## Avoid
Unapproved destructive testing, uncontrolled production blast radius, tests without rollback and claims of resilience based only on architecture diagrams.
