# Scope and Baseline — Performance Engineering Fundamentals

## Objective
Establish a repeatable method to define, measure, diagnose, and improve application performance.

## Example scenario
For an order API, capture request mix, payload sizes, concurrency, p95/p99 latency, errors, CPU, heap, DB pool wait, and downstream time before tuning.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
