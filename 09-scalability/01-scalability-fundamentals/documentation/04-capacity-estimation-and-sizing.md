# Capacity Estimation and Sizing

- Average TPS = daily requests / 86,400.
- Peak TPS = average TPS × observed or business-approved peak factor.
- Approximate concurrency = arrival rate × average time in system (Little's Law).
- Daily raw data = records/day × average bytes/record.
- Retained storage must include indexes, replicas, backups, compression, and growth.

Worked example: 25 million requests/day ≈ 289 requests/second average. With an illustrative peak factor of 5, peak demand is about 1,447 requests/second. At 200 ms average time in system, first-order concurrency is about 289. This is an estimate, not a sizing result; validate with load tests and dependency amplification.
