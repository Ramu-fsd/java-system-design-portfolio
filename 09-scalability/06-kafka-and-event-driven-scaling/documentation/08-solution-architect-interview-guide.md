# Solution Architect Interview Guide — Kafka and Event-Driven Scaling

## Questions
1. How do you identify the bottleneck in a system that cannot handle peak TPS?
2. When would you choose vertical scaling, horizontal scaling, partitioning, or caching?
3. How do you estimate capacity and concurrency?
4. Why might adding pods or Kafka consumers fail to improve throughput?
5. How do you protect a database during autoscaling?
6. How do you scale financial workflows without duplicate or lost transactions?
7. How do you balance resilience, headroom, and cloud cost?

## Scenario
A payment-event topic has 24 partitions. Adding 40 consumers does not provide 40-way parallelism for that topic in one group; validate key skew and downstream throughput.

## Strong answer structure
Clarify growth and business objectives → quantify workload → identify bottleneck → choose pattern → explain trade-offs → validate with tests → define operational guardrails.
