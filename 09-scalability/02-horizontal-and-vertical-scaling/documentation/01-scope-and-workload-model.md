# Scope and Workload Model — Horizontal and Vertical Scaling

## Objective
Choose scale-up or scale-out strategies based on workload characteristics, limits, cost, and resilience.

## Scenario
Scale Spring Boot replicas horizontally only after moving session state out of process and validating DB and downstream capacity.

## Workload questions
- What are average, peak, burst, and seasonal request rates?
- What is the read/write and synchronous/asynchronous mix?
- What are payload size, data volume, retention, and growth assumptions?
- Which dependencies are called per request or event?
- What are the business criticality and degradation priorities?

## Workload model
Document arrival rate, concurrency, service time, payload, data size, cache hit ratio, and dependency call amplification.
