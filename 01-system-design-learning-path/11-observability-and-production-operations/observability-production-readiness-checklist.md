# Observability and Production Operations — Review Checklist

Use this checklist during architecture reviews and production-readiness assessments. Mark each item as **Yes / No / N/A**, record evidence, and assign an owner for gaps.

## 1. Service instrumentation
- [ ] Service, environment, version, and region are consistently identifiable.
- [ ] Structured logs use a documented schema and UTC timestamps.
- [ ] Trace IDs and span IDs are available across service boundaries.
- [ ] Correlation IDs and business transaction references are handled consistently.
- [ ] HTTP, database, messaging, and external dependency calls are instrumented.
- [ ] Trace context is propagated through Kafka headers.
- [ ] Sampling and telemetry export behavior are documented and load-tested.

## 2. Security and privacy
- [ ] Secrets, tokens, credentials, PAN/CVV, and private keys are never logged.
- [ ] PII masking/minimization rules are implemented and tested.
- [ ] Application diagnostics and audit records have appropriate separation.
- [ ] Access control, retention, integrity, and deletion policies are defined.
- [ ] Trace attributes and metric labels are reviewed for sensitive/high-cardinality data.

## 3. Metrics and dashboards
- [ ] RED metrics exist for every customer-facing service/API.
- [ ] USE metrics exist for critical compute, storage, network, and pools.
- [ ] JVM heap, GC, thread, and CPU metrics are available.
- [ ] Database pool wait, query latency, locks, and errors are monitored.
- [ ] Kafka throughput, consumer lag, retries, rebalances, and DLQ depth are monitored.
- [ ] Redis latency, memory, evictions, and connection failures are monitored.
- [ ] OpenShift/Kubernetes pod restarts, readiness, CPU throttling, memory, and HPA are visible.
- [ ] Business journey dashboards distinguish acceptance, processing, ledger posting, and settlement.
- [ ] Dashboard owners and operational use cases are documented.

## 4. SLIs, SLOs, and alerts
- [ ] SLIs have precise numerator, denominator, eligibility, and measurement windows.
- [ ] SLOs reflect customer/business expectations and are approved by stakeholders.
- [ ] SLA commitments are distinguished from internal SLOs.
- [ ] Error-budget policy and release implications are documented.
- [ ] Alerts are actionable, deduplicated, severity-classified, and routed to an owner.
- [ ] Alerts include impact, dashboard, runbook, and escalation information.
- [ ] Alert thresholds and burn-rate windows are tested against historical data.
- [ ] No critical alert depends only on a single infrastructure utilization threshold.

## 5. Incident response
- [ ] Severity definitions and incident command roles are documented.
- [ ] On-call coverage and escalation paths are tested.
- [ ] Communication templates and stakeholder update cadence are defined.
- [ ] Runbooks include safe diagnostics, mitigation, rollback, and recovery verification.
- [ ] Business correctness and reconciliation are checked before declaring recovery.
- [ ] Postmortems are blameless and corrective actions have owners and due dates.
- [ ] Lessons from incidents feed back into architecture, testing, and alerting.

## 6. Application and platform readiness
- [ ] Liveness, readiness, and startup probes have distinct, appropriate behavior.
- [ ] Readiness does not cause cascading failure during temporary dependency incidents.
- [ ] Graceful shutdown and connection draining are verified.
- [ ] Resource requests/limits and HPA behavior are load-tested.
- [ ] Timeouts, retries, bulkheads, and connection-pool limits are consistent.
- [ ] Telemetry failure cannot unexpectedly exhaust application resources.
- [ ] Deployment verification and rollback procedures are documented.
- [ ] Backup, restore, failover, and disaster-recovery exercises are current.

## 7. Financial workflow correctness
- [ ] Payment acceptance is not confused with final settlement.
- [ ] Idempotency and duplicate-event handling are designed and tested.
- [ ] Unknown outcomes after timeouts have a status-query/reconciliation path.
- [ ] Kafka consumer recovery and replay preserve business correctness.
- [ ] Ledger and external-rail reconciliation is observable and owned.
- [ ] Alerts exist for payment age, stuck states, settlement delay, and reconciliation breaks.

## Review record

| Field | Value |
|---|---|
| Service / system | |
| Environment | |
| Reviewer | |
| Review date | |
| Critical gaps | |
| Risk owner | |
| Target remediation date | |
| Go-live decision / conditions | |
