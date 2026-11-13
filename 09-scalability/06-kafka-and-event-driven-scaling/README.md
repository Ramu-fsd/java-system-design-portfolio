# Kafka and Event-Driven Scaling

## Purpose
Scale asynchronous workloads through partitions, consumer groups, and bounded processing.

## Key design considerations
- Choose partition keys to balance ordering, locality, and load distribution.
- Consumer parallelism is constrained by partition count for a consumer group.
- Monitor lag, oldest-event age, processing duration, rebalances, retries, and DLQ volume.
- Protect databases and downstream APIs with bounded concurrency and backpressure.

## Real-world scenario
A payment-event topic has 24 partitions. Adding 40 consumers does not provide 40-way parallelism for that topic in one group; validate key skew and downstream throughput.

## Included material
Eight architecture and engineering documents, an editable Draw.io diagram, and a Mermaid flow.
