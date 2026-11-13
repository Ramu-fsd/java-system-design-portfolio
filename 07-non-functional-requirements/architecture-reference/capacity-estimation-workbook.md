# Capacity Estimation Workbook

## Core formulas
- Average TPS = daily transactions / 86,400.
- Peak TPS = average TPS × measured or approved peak factor.
- Concurrent requests ≈ arrival rate × average response time (Little's Law).
- Daily storage ≈ records/day × average stored bytes × overhead factor.
- Retained storage ≈ daily storage × retention days, adjusted for compression, indexes, backups, and replicas.

## Worked example (illustrative)
20 million API operations/day gives about 231.5 operations/second average. With a measured peak factor of 6, peak estimate is about 1,389 operations/second. At 180 ms average service time, approximate in-flight concurrency is 1,389 × 0.18 ≈ 250.

Validate workload mix, burst duration, retries, cache hit ratio, DB work per request, and downstream quotas through load testing.
