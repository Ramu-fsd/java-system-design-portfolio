# Scope and Baseline — Concurrency, Threading and Virtual Threads

## Objective
Choose execution models and concurrency controls that improve utilization without exhausting dependencies.

## Example scenario
Virtual threads may simplify high-concurrency blocking I/O, but they do not increase database connection limits or partner API quotas.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
