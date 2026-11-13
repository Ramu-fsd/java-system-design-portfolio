# IoT Telemetry and Alerting Events

**Domain:** IoT / connected devices

## Business problem
Collect high-volume device telemetry, enrich and aggregate it, detect anomalies, and notify operational systems.

## Architecture at a glance
See `diagrams/high-level-architecture.drawio`, `diagrams/event-flow.drawio`, and `mermaid/high-level-architecture.mmd`.

## Main capabilities
- **Devices / Gateways** — domain capability or platform component.
- **IoT Ingestion** — domain capability or platform component.
- **Device Identity** — domain capability or platform component.
- **Kafka Telemetry Topics** — domain capability or platform component.
- **Stream Processing** — domain capability or platform component.
- **Alerting Service** — domain capability or platform component.
- **Time-series Store** — domain capability or platform component.
- **Object Storage / Data Lake** — domain capability or platform component.
- **Operations Dashboard** — domain capability or platform component.

## Key event catalogue
- `TelemetryReceived`
- `DeviceOnline`
- `DeviceOffline`
- `ThresholdBreached`
- `FirmwareUpdateRequested`
- `DeviceHealthChanged`

## Partition key
`deviceId or tenantId + deviceId` — validate key cardinality, hot-key risk, and required ordering scope before production.

## Architect's focus
Plan for bursty reconnect storms, duplicate packets, clock skew, late arrivals, and device identity lifecycle. Apply tenant isolation, payload limits, retention tiers, and privacy controls.

## Further reading
- `documentation/architecture-overview.md`
- `documentation/event-contracts.md`
- `documentation/reliability-and-failure-handling.md`
- `documentation/security-nfr-and-operations.md`
- `documentation/architecture-decisions.md`

This is an illustrative reference architecture, not a production deployment blueprint.
