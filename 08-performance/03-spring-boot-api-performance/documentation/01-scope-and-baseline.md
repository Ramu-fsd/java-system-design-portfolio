# Scope and Baseline — Spring Boot API and Request Performance

## Objective
Reduce end-to-end API latency and improve throughput without weakening correctness or security.

## Example scenario
A customer-profile endpoint has high p99 latency. Break down gateway, auth, service, DB, and partner API time rather than increasing pod replicas immediately.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
