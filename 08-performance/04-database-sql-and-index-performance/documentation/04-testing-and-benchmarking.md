# Testing and Benchmarking

- Baseline: establish normal behavior and measurement quality.
- Load: validate expected workload and peak.
- Stress: identify limits and safe failure behavior.
- Spike: validate sudden demand changes.
- Soak: expose leaks, queue growth, and long-running degradation.
- Capacity: determine sustainable throughput with headroom.
- Regression: compare versions using the same workload and data.

Avoid unrealistic tiny datasets, un-warmed runtimes, uncontrolled test clients, and averages that hide tail latency. Include correctness assertions and error rates.
