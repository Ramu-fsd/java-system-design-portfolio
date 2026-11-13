# Scope and Baseline — Load Testing, Profiling and Benchmarking

## Objective
Build credible performance evidence through realistic workload models and repeatable experiments.

## Example scenario
A load test should represent the production transaction mix and dependency behavior; report p50/p95/p99 and error rates, not just average response time.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
