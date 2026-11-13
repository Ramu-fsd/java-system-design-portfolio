# Architecture and Optimization Options

## Topic-specific design considerations
1. Map the critical path and assign a latency budget to each component.
2. Estimate TPS, concurrency, data growth, and dependency demand before selecting capacity.
3. Find the true bottleneck and quantify the impact of each proposed change.
4. Protect correctness, security, and auditability while optimizing.
5. Document before/after evidence, residual bottlenecks, and operational guardrails.

## Optimization sequence
1. Remove unnecessary work and network hops.
2. Fix inefficient queries and data access.
3. Bound concurrency and queueing.
4. Apply caching only where freshness and correctness permit.
5. Tune JVM/runtime and infrastructure from profiling evidence.
6. Scale horizontally only after checking dependency capacity.

Record expected benefit, correctness risk, complexity, cost, rollback plan, and measured result.
