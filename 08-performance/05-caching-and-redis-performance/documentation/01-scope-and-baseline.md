# Scope and Baseline — Caching and Redis Performance

## Objective
Use caching to reduce repeated work while preserving freshness, correctness, and controlled failure behavior.

## Example scenario
Cache reference data with an explicit freshness policy. For balance or ledger state, define authoritative reads and consistency requirements before caching.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
