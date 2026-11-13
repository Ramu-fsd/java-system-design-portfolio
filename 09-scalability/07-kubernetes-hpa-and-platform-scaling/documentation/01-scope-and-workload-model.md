# Scope and Workload Model — Kubernetes HPA and Platform Scaling

## Objective
Configure application and platform autoscaling without overwhelming shared infrastructure.

## Scenario
On ROSA/OpenShift on AWS, HPA can add pods but does not automatically increase RDS capacity, Kafka partitions, or external partner quotas.

## Workload questions
- What are average, peak, burst, and seasonal request rates?
- What is the read/write and synchronous/asynchronous mix?
- What are payload size, data volume, retention, and growth assumptions?
- Which dependencies are called per request or event?
- What are the business criticality and degradation priorities?

## Workload model
Document arrival rate, concurrency, service time, payload, data size, cache hit ratio, and dependency call amplification.
