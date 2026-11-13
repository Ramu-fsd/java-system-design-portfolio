# Scope and Baseline — Kafka Throughput and Consumer Lag

## Objective
Optimize event throughput and processing latency while preserving ordering, delivery semantics, and recoverability.

## Example scenario
A payment-event consumer group accumulates lag. Determine whether the bottleneck is partition skew, slow DB writes, downstream calls, consumer CPU, or rebalances before adding consumers.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
