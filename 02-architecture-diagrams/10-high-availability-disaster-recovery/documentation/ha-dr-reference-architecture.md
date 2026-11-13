# HA and DR Reference Architecture

## Distinguish the objectives
- High availability minimizes service interruption within a failure domain.
- Disaster recovery restores service after a major disruption, often across regions.
- Backup protects recoverable historical data and supports corruption/deletion recovery.
- Business continuity sustains priority business processes through technology or facility disruption.

## Architecture layers
DNS/traffic management, edge, identity, network, compute, application, data, messaging, secrets/PKI, observability, deployment automation and business operations all need recovery consideration.

## Failure-domain design
Identify process, pod, node, rack/zone, region, provider, identity, DNS, network, data and operator-error failure domains. Document what fails together.
