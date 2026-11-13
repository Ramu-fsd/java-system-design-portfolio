# Scope and Baseline — Java 21 JVM and Garbage Collection

## Objective
Diagnose Java runtime behavior across heap, allocation, garbage collection, threads, and container limits.

## Example scenario
A Spring Boot service in a ROSA pod shows rising memory and restarts. Compare heap occupancy after GC, allocation rate, native memory, container RSS, GC pauses, and OOM events.

## Baseline checklist
- Identify the business journey, endpoint/event flow, and user impact.
- Capture normal, peak, burst, and degraded workload assumptions.
- Record throughput, p50/p95/p99 latency, error rate, and saturation.
- Capture payload size, data volume, cache state, and dependency profile.
- Record version, configuration, environment, and test duration.

## Hypothesis template
Under **[workload]**, **[operation]** experiences **[symptom]** because **[suspected bottleneck]**. Validate using **[metrics/profiling evidence]** and compare against **[acceptance criteria]**.
