# Scope and Baseline — End-to-End Performance Case Studies

## Objective
Apply performance engineering to realistic enterprise and fintech workflows.

## Example scenario
Case studies include fund transfer, payment gateway, customer search, Kafka event processing, and high-volume order APIs. Numerical targets are illustrative and require workload-specific validation.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
