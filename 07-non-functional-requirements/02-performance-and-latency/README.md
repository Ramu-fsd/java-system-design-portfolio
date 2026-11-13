# Performance and Latency

## Purpose
Translate user experience into measurable latency, throughput, concurrency, and resource objectives.

## Key architecture considerations
- Specify latency percentiles (p50, p95, p99) for named operations; averages hide tail latency.
- Measure end-to-end latency and component latency separately, including queue wait, database time, and downstream calls.
- Define workload shape: steady-state, peak, burst, ramp-up, payload size, read/write mix, and concurrency.
- Use load, stress, spike, soak, and capacity tests; test realistic data volumes and cache hit ratios.
- Set timeouts from an end-to-end deadline and propagate remaining time across service calls.

## Real-world example
Example: payment-status read p95 below 250 ms and p99 below 700 ms at 1,500 requests/second, under a stated payload and data-volume profile. Treat these as example targets, not universal banking standards.

## Included documentation
Eight focused documents cover scope, measurable requirements, architecture, validation, operations, trade-offs, review checklist, and interview discussion. Editable Draw.io and Mermaid diagrams are also included.

Every NFR should have a measurable indicator, a target or threshold, workload/context, validation method, and accountable owner.
