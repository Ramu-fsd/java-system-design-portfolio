# Scope and Baseline — Production Performance and Observability

## Objective
Detect performance degradation early and connect user impact to infrastructure and dependency signals.

## Example scenario
For a p99 latency incident, compare request traces with pod CPU throttling, JVM pauses, DB pool wait, SQL time, and downstream latency.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
