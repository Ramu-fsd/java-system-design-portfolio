# Performance Engineering — Solution Architect Portfolio

A practical performance engineering reference for Java 21, Spring Boot, Kafka, relational databases, Redis, and OpenShift/ROSA on AWS.

## Topics
- [Performance Engineering Fundamentals](./01-performance-engineering-fundamentals/README.md)
- [Java 21 JVM and Garbage Collection](./02-java21-jvm-and-garbage-collection/README.md)
- [Spring Boot API and Request Performance](./03-spring-boot-api-performance/README.md)
- [Database, SQL and Index Performance](./04-database-sql-and-index-performance/README.md)
- [Caching and Redis Performance](./05-caching-and-redis-performance/README.md)
- [Kafka Throughput and Consumer Lag](./06-kafka-throughput-and-consumer-lag/README.md)
- [Concurrency, Threading and Virtual Threads](./07-concurrency-threading-and-virtual-threads/README.md)
- [Load Testing, Profiling and Benchmarking](./08-load-testing-profiling-and-benchmarking/README.md)
- [Production Performance and Observability](./09-performance-in-production-and-observability/README.md)
- [End-to-End Performance Case Studies](./10-end-to-end-performance-case-studies/README.md)

## Performance investigation workflow
1. Define the affected business journey and user impact.
2. Establish a reproducible baseline and realistic workload.
3. Inspect end-to-end traces and component-level saturation.
4. Form a bottleneck hypothesis and change one variable at a time.
5. Re-test correctness, throughput, tail latency, and failure behavior.
6. Document the result and add production monitoring.

All example numbers are illustrative. Validate against real traffic, data volume, dependency limits, and business objectives.
