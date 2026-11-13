# Kubernetes HPA and Platform Scaling

## Purpose
Configure application and platform autoscaling without overwhelming shared infrastructure.

## Key design considerations
- Select metrics that represent workload pressure; CPU alone may not reflect queueing or I/O saturation.
- Set min/max replicas, scale-up/down policies, stabilization, and resource requests accurately.
- Understand pod scheduling, node capacity, cluster autoscaling, startup latency, and disruption budgets.
- Test scaling behavior and dependency protection under bursts and partial outages.

## Real-world scenario
On ROSA/OpenShift on AWS, HPA can add pods but does not automatically increase RDS capacity, Kafka partitions, or external partner quotas.

## Included material
Eight architecture and engineering documents, an editable Draw.io diagram, and a Mermaid flow.
