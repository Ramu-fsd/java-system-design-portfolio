# Solution Architect Interview Guide — Kafka Throughput and Consumer Lag

## Questions
1. How do you investigate a high-p99 API latency issue?
2. How do you distinguish CPU, memory, database, network, and queue bottlenecks?
3. What evidence would justify a JVM or GC tuning change?
4. How do you size concurrency and connection pools?
5. When does caching improve performance, and when can it harm correctness?
6. How do you diagnose Kafka consumer lag?
7. How do you prove that an optimization improved production behavior?

## Scenario
A payment-event consumer group accumulates lag. Determine whether the bottleneck is partition skew, slow DB writes, downstream calls, consumer CPU, or rebalances before adding consumers.

## Strong answer structure
Clarify impact → establish baseline → inspect traces and saturation → isolate bottleneck → propose bounded change → load/fault test → verify correctness → monitor and document.
