# Scope and Workload Model — Kafka and Event-Driven Scaling

## Objective
Scale asynchronous workloads through partitions, consumer groups, and bounded processing.

## Scenario
A payment-event topic has 24 partitions. Adding 40 consumers does not provide 40-way parallelism for that topic in one group; validate key skew and downstream throughput.

## Workload questions
- What are average, peak, burst, and seasonal request rates?
- What is the read/write and synchronous/asynchronous mix?
- What are payload size, data volume, retention, and growth assumptions?
- Which dependencies are called per request or event?
- What are the business criticality and degradation priorities?

## Workload model
Document arrival rate, concurrency, service time, payload, data size, cache hit ratio, and dependency call amplification.
