# Scope and Workload Model — Caching and Content Distribution

## Objective
Reduce repeated computation and origin load through layered caching and content delivery.

## Scenario
Host a React static UI in S3 behind CloudFront while APIs remain behind the approved API ingress. Invalidate changed assets or use content-hashed filenames.

## Workload questions
- What are average, peak, burst, and seasonal request rates?
- What is the read/write and synchronous/asynchronous mix?
- What are payload size, data volume, retention, and growth assumptions?
- Which dependencies are called per request or event?
- What are the business criticality and degradation priorities?

## Workload model
Document arrival rate, concurrency, service time, payload, data size, cache hit ratio, and dependency call amplification.
