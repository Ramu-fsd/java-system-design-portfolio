# Solution Architect Interview Guide — Production Performance and Observability

## Questions
1. How do you investigate a high-p99 API latency issue?
2. How do you distinguish CPU, memory, database, network, and queue bottlenecks?
3. What evidence would justify a JVM or GC tuning change?
4. How do you size concurrency and connection pools?
5. When does caching improve performance, and when can it harm correctness?
6. How do you diagnose Kafka consumer lag?
7. How do you prove that an optimization improved production behavior?

## Scenario
For a p99 latency incident, compare request traces with pod CPU throttling, JVM pauses, DB pool wait, SQL time, and downstream latency.

## Strong answer structure
Clarify impact → establish baseline → inspect traces and saturation → isolate bottleneck → propose bounded change → load/fault test → verify correctness → monitor and document.
