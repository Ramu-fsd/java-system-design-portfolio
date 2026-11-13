# Solution Architect Interview Guide — Capacity Planning and Cost Efficiency

## Questions
1. How do you identify the bottleneck in a system that cannot handle peak TPS?
2. When would you choose vertical scaling, horizontal scaling, partitioning, or caching?
3. How do you estimate capacity and concurrency?
4. Why might adding pods or Kafka consumers fail to improve throughput?
5. How do you protect a database during autoscaling?
6. How do you scale financial workflows without duplicate or lost transactions?
7. How do you balance resilience, headroom, and cloud cost?

## Scenario
For 25 million requests/day, calculate average TPS, apply an evidence-based peak factor, estimate concurrency, then load-test the full dependency path.

## Strong answer structure
Clarify growth and business objectives → quantify workload → identify bottleneck → choose pattern → explain trade-offs → validate with tests → define operational guardrails.
