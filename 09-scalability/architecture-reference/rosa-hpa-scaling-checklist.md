# ROSA / OpenShift HPA Scaling Checklist

- Define CPU/memory requests and limits from measured behavior.
- Choose scaling metrics that reflect workload pressure (CPU, memory, queue depth, or custom metrics where supported).
- Set min/max replicas, scale-up/down policies, stabilization, and startup allowance.
- Validate pod scheduling, node capacity, cluster autoscaling, topology spread, and disruption budgets.
- Configure readiness, graceful shutdown, and connection draining.
- Protect RDS, Kafka, Redis, and partner APIs with concurrency/connection limits.
- Test bursts, slow dependencies, and scale-down under active traffic.

HPA adds application replicas; it does not automatically scale the database, Kafka partitions, or external quotas.
