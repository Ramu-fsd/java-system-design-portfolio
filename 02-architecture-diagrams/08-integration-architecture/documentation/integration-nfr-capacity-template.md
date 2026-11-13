# Integration NFR and Capacity Template

| Dimension | Capture |
|---|---|
| Volume | Average/peak requests, events or files per second/day |
| Burst | Peak-to-average ratio and burst duration |
| Payload | Typical and maximum payload size |
| Latency | p50/p95/p99 and end-to-end deadline |
| Availability | Provider and integration availability objectives |
| Timeout | Connect/read/overall deadline and downstream budget |
| Retry | Retryable errors, attempts, backoff and jitter |
| Delivery | At-most/at-least-once assumptions, ordering and duplicates |
| Recovery | Replay horizon, RPO/RTO and reconciliation target |
| Security | Identity, encryption, audit and retention |
| Cost | Gateway, broker, transfer, network and support cost |

Validate with representative load, partner failure simulations, soak tests, replay tests and operational exercises. Illustrative targets are not service guarantees.
