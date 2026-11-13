# Caching and Data Access Review Checklist

## Data correctness
- [ ] Source of truth is explicit for every cached value.
- [ ] Maximum acceptable staleness is agreed with the business.
- [ ] Read-after-write requirements are documented.
- [ ] Cache invalidation triggers and failure behavior are defined.
- [ ] Financial decisions do not rely on an unsafe stale cache.

## Key and TTL design
- [ ] Keys are deterministic, scoped, and versioned where needed.
- [ ] TTL is selected per data type and freshness requirement.
- [ ] TTL jitter or refresh-ahead is considered for hot data.
- [ ] Key cardinality and memory consumption are estimated.
- [ ] Sensitive data is not exposed in keys or cache values unnecessarily.

## Resilience
- [ ] Cache miss and Redis outage fallback are bounded.
- [ ] Database capacity can tolerate tested cache degradation.
- [ ] Stampede and hot-key mitigation are designed.
- [ ] Retry and timeout policies avoid retry storms.
- [ ] Eviction and memory-pressure behavior is understood.

## Security and operations
- [ ] Authentication, authorization, TLS, and network isolation are applied.
- [ ] Secrets are managed and rotated safely.
- [ ] Hit/miss ratio, latency, evictions, memory, and errors are monitored.
- [ ] Invalidation lag and stale-read behavior can be diagnosed.
- [ ] Failover and cache-rebuild procedures are tested.
