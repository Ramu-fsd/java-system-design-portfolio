# Scope and Baseline — Database, SQL and Index Performance

## Objective
Find and resolve database bottlenecks through query plans, indexing, data access patterns, and connection management.

## Example scenario
For an account search query, compare execution plans and logical reads before and after a composite index; verify write impact and index selectivity.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
