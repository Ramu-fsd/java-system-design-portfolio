# Performance Engineering Fundamentals

## Purpose
Establish a repeatable method to define, measure, diagnose, and improve application performance.

## Key areas
- Start with a measurable user journey and baseline before changing code or infrastructure.
- Track throughput, latency percentiles, error rate, saturation, and resource efficiency together.
- Separate test environment effects from production behavior and document workload assumptions.
- Use a hypothesis-driven loop: observe, isolate, change one variable, measure, and retain evidence.

## Real-world scenario
For an order API, capture request mix, payload sizes, concurrency, p95/p99 latency, errors, CPU, heap, DB pool wait, and downstream time before tuning.

## Included
- Eight focused engineering documents under `documentation/`
- Editable Draw.io architecture/performance flow
- Mermaid investigation flow
