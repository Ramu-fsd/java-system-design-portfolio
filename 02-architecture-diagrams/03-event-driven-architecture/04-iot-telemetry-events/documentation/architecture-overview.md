# IoT Telemetry and Alerting Events — Architecture Overview

## Context
Collect high-volume device telemetry, enrich and aggregate it, detect anomalies, and notify operational systems.

## Components
- **Devices / Gateways** — domain capability or platform component.
- **IoT Ingestion** — domain capability or platform component.
- **Device Identity** — domain capability or platform component.
- **Kafka Telemetry Topics** — domain capability or platform component.
- **Stream Processing** — domain capability or platform component.
- **Alerting Service** — domain capability or platform component.
- **Time-series Store** — domain capability or platform component.
- **Object Storage / Data Lake** — domain capability or platform component.
- **Operations Dashboard** — domain capability or platform component.

## Event flow
1. A user, upstream system, or device initiates a business command.
2. The owning service validates the command and commits its local state.
3. The service records an outbox event in the same local transaction where applicable.
4. A relay/CDC process publishes the event to the broker.
5. Independent consumer groups react and update only their own data stores.
6. The platform tracks business completion, failures, and reconciliation independently of transport acknowledgement.

## Domain-specific considerations
Plan for bursty reconnect storms, duplicate packets, clock skew, late arrivals, and device identity lifecycle. Apply tenant isolation, payload limits, retention tiers, and privacy controls.

## Ownership boundaries
Each service owns its schema and write model. Consumers may maintain read models or projections, but must not write into another service's database. Cross-service workflows use events, commands, and explicit process state.
