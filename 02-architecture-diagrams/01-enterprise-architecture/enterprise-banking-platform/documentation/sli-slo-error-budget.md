# SLIs, SLOs and Error Budgets

## 1. Definitions

- **SLI (Service Level Indicator):** a measured indicator of service behavior, such as successful eligible requests divided by total eligible requests.
- **SLO (Service Level Objective):** the target for an SLI over a defined window.
- **SLA (Service Level Agreement):** a formal agreement, often with contractual consequences. An internal SLO is not automatically an SLA.
- **Error budget:** the tolerated unreliability implied by an SLO over its measurement window.

## 2. Example availability math

For a 30-day month:
- 99.9% availability allows approximately 43.2 minutes of unavailability.
- 99.95% allows approximately 21.6 minutes.
- 99.99% allows approximately 4.32 minutes.

These are arithmetic illustrations. Actual measurement must define eligible requests, planned maintenance, dependency attribution and partial degradation.

## 3. Good SLI design

For an API:
`Availability SLI = successful eligible requests / total eligible requests`

Define which status codes count as success, how client errors are treated, and whether dependency failures are attributed to the service. Measure latency using request distributions, not averages alone. Report p50, p95 and p99 with a clearly defined request population.

For asynchronous processing, use event age or end-to-end completion time rather than only consumer throughput.

For fund transfers, technical API availability is not sufficient. Add correctness-oriented indicators such as duplicate posting count, reconciliation breaks and unresolved transfer state age. Financial correctness controls should have stricter treatment than ordinary latency objectives.

## 4. Error-budget policy

When the budget is healthy:
- Continue planned delivery with normal safeguards.
- Review trends and recurring incidents.

When burn rate is elevated:
- Prioritize reliability fixes.
- Increase release scrutiny for the affected service.
- Run targeted load or failure tests.

When the budget is exhausted:
- Follow the organization's agreed policy, which may pause non-essential changes and prioritize risk reduction.
- Do not automatically stop emergency security or correctness fixes.

## 5. Alerting on burn rate

Use multi-window, multi-burn-rate alerting rather than a single static threshold. Fast burn detects severe incidents quickly; slow burn detects sustained degradation. Tune thresholds to service criticality and paging capacity.

## 6. Governance

Each SLO needs:
- Business owner and technical owner.
- User journey and measurement specification.
- Dashboard and alert.
- Exclusions and dependencies.
- Error-budget policy.
- Review cadence and change history.
