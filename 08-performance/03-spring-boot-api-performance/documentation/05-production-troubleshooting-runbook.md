# Production Performance Troubleshooting Runbook

1. Confirm user impact, affected journey, start time, and blast radius.
2. Check traffic changes, deployment changes, feature flags, and dependency incidents.
3. Compare p95/p99, error rate, throughput, CPU throttling, memory, and saturation.
4. Inspect traces to identify the slow segment.
5. Check DB pool wait/slow queries, Kafka lag, Redis latency, and external quotas.
6. Apply the safest containment action; avoid uncontrolled retries or scaling.
7. Verify recovery and business correctness; preserve evidence.
8. Record root cause, contributing factors, and preventive actions.

Escalate when customer impact, financial correctness, data integrity, or security may be affected.
