# Scope and Workload Model — Distributed Systems and Backpressure

## Objective
Prevent overload propagation across service boundaries and asynchronous pipelines.

## Scenario
If a payment processor slows down, cap in-flight requests and queue safely; do not let unbounded retries exhaust API threads and database connections.

## Workload questions
- What are average, peak, burst, and seasonal request rates?
- What is the read/write and synchronous/asynchronous mix?
- What are payload size, data volume, retention, and growth assumptions?
- Which dependencies are called per request or event?
- What are the business criticality and degradation priorities?

## Workload model
Document arrival rate, concurrency, service time, payload, data size, cache hit ratio, and dependency call amplification.
