# Failure Modes and Resilience — Enterprise High Availability Architecture

## Failure mode inventory
- Instance/pod crash or node loss.
- Availability-zone network or infrastructure failure.
- Regional outage or regional control-plane impairment.
- Database failover, replication lag or storage corruption.
- Kafka/broker unavailability, partition leadership or consumer backlog.
- DNS, identity provider, certificate authority, Vault or KMS dependency failure.
- External provider timeout with unknown business outcome.
- Bad deployment, configuration or destructive operator action.

## Resilience controls
- Multi-instance placement and topology spread across failure domains.
- Health-based routing and graceful connection draining.
- Timeouts, bounded retries with jitter, circuit breakers and bulkheads.
- Idempotency, outbox/CDC, replay controls and business reconciliation.
- Backpressure, load shedding and reduced-function modes.
- Tested backup, restore and regional recovery.

## Risk and trade-offs
Document the probability/impact, detection method, containment, recovery owner, residual risk and evidence for each critical failure mode.
