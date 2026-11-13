# Scope and Workload Model — Stateless Services and Elasticity

## Objective
Design application tiers that can add or remove instances safely as demand changes.

## Scenario
An API service on ROSA scales from 4 to 18 pods. Requests remain portable because sessions are externalized and each pod can terminate gracefully.

## Workload questions
- What are average, peak, burst, and seasonal request rates?
- What is the read/write and synchronous/asynchronous mix?
- What are payload size, data volume, retention, and growth assumptions?
- Which dependencies are called per request or event?
- What are the business criticality and degradation priorities?

## Workload model
Document arrival rate, concurrency, service time, payload, data size, cache hit ratio, and dependency call amplification.
