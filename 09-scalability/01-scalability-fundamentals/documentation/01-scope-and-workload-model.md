# Scope and Workload Model — Scalability Fundamentals

## Objective
Understand how systems sustain growth in users, traffic, data, and workload complexity.

## Scenario
A banking API grows from 300 to 2,000 TPS. Determine whether CPU, database connections, query throughput, Kafka partitions, or a partner quota is the limiting factor.

## Workload questions
- What are average, peak, burst, and seasonal request rates?
- What is the read/write and synchronous/asynchronous mix?
- What are payload size, data volume, retention, and growth assumptions?
- Which dependencies are called per request or event?
- What are the business criticality and degradation priorities?

## Workload model
Document arrival rate, concurrency, service time, payload, data size, cache hit ratio, and dependency call amplification.
