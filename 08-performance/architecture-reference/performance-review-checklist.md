# Performance Architecture Review Checklist

- [ ] Critical journeys and latency boundaries are defined.
- [ ] Workload mix, peak, burst, concurrency, and data volume are documented.
- [ ] p50/p95/p99, throughput, errors, and saturation are measured.
- [ ] Traces cover synchronous and asynchronous paths.
- [ ] JVM, DB, Kafka, Redis, and downstream bottlenecks are considered.
- [ ] Capacity and dependency limits are validated.
- [ ] Load, stress, spike, soak, and regression tests are appropriate.
- [ ] Correctness and security are preserved by optimizations.
- [ ] Runbooks, alerts, and before/after evidence are retained.
