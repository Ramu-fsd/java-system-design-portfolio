# NFR Targets and Validation Register

> All example targets below are placeholders for architecture workshops. Business, risk, security, operations and compliance stakeholders must approve actual targets.

| NFR category | Measure | Candidate target / policy | Validation evidence |
|---|---|---|---|
| API latency | p95 / p99 by journey | Set per journey; example p95 300–500 ms for selected APIs | End-to-end load test |
| Availability | Successful eligible requests | Candidate 99.9% monthly for selected services | SLI dashboard and incident records |
| Throughput | Sustained and burst RPS | Forecast-driven; define per journey | Peak and spike tests |
| Scalability | Time to add serving capacity | Must fit burst profile and SLO | HPA/node scale test |
| Database | Pool wait, query latency, lock time | No sustained pool saturation or unbounded lock waits | DB and application telemetry |
| Kafka | Event age and consumer lag | Business-specific freshness threshold | Lag and broker dashboards |
| Resilience | Dependency failure behavior | Bounded retries, bulkheads, graceful degradation | Fault injection |
| Recovery | RTO / RPO | Business-impact-analysis approved | DR exercise and restore evidence |
| Security | Authentication, authorization, audit | Approved security control baseline | Threat model and security testing |
| Observability | Trace/log/metric coverage | Every critical journey traceable end-to-end | Synthetic journey and trace review |
| Data integrity | Duplicate or missing financial postings | Zero tolerance for incorrect ledger postings | Reconciliation and invariant tests |

## Required decisions before production

1. Define business-critical journeys and transaction criticality.
2. Agree service-level indicators, objectives and error-budget policy.
3. Complete business impact analysis and approve RTO/RPO.
4. Establish normal, peak, burst and degraded workload forecasts.
5. Define dependency budgets and maximum concurrency.
6. Confirm database ownership, connection budgets and failover design.
7. Confirm Kafka partition strategy, retention, replication and recovery.
8. Approve data retention, audit and privacy controls.
9. Define test data strategy and production-like test environment.
10. Record test evidence, residual risks, owners and sign-off.

## Review cadence

Review targets quarterly and after major releases, material traffic changes, incidents, data-model changes, infrastructure changes or changes to critical dependencies.
