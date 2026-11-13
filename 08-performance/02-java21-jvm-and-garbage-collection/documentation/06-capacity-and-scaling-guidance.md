# Capacity and Scaling Guidance

Estimate average and peak request rate, concurrency, payloads, transaction mix, data growth, and per-request dependency work.

Little's Law: concurrency ≈ arrival rate × average time in system, with consistent units.

For OpenShift/ROSA, inspect CPU requests/limits, throttling, memory limits, HPA behavior, replica startup time, readiness, topology, and disruption budgets. HPA does not create database or partner capacity.

Scale the bottleneck only after validating downstream headroom, connection limits, partition counts, and quotas.
