# Architecture Overview — Banking Active-Passive Disaster Recovery

## Objective
A banking DR architecture with a primary region, standby recovery region, data replication, controlled failover, transaction reconciliation and tested RTO/RPO objectives.

## End-to-end behavior
The primary region serves production traffic and replicates data to a standby region using service-specific mechanisms. Health and replication lag are monitored. During a declared regional disaster, incident command validates data state and recovery readiness, promotes the standby data tier, brings up application capacity, validates dependencies and changes traffic routing. Business reconciliation follows before full service restoration.

## Scope and dependencies
Include DNS/global traffic management, edge/WAF, identity, application runtime, data stores, messaging, cache, secrets/PKI, observability, deployment automation and external providers. Document regional and zonal dependencies.

## Architecture principle
Define RPO and RTO per business capability and data store. Replication is not the same as backup, and failover is not complete until data integrity and business operations are validated.

## Recovery ownership
Identify incident commander, application owner, data owner, platform/network owner, security owner, business decision maker and communications lead.
