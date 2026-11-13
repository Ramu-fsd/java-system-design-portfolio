# ROSA on AWS — Multi-AZ and Multi-Region Resilience

## Multi-AZ
Spread application replicas across worker nodes and availability zones where the cluster topology supports it. Use topology spread/anti-affinity, pod disruption budgets, readiness probes and capacity headroom. Validate storage and load balancer zone behavior.

## Regional recovery
A second ROSA cluster is a separate regional deployment with its own networking, identity integration, secrets/PKI, registry access, observability, DNS and data recovery dependencies. Cluster backup alone does not recover all external services or application data.

## AWS dependencies
Document VPC/subnets, route tables, security groups, load balancers, DNS authority, KMS, object storage, database services, private connectivity and quota/capacity constraints. Validate service availability and regional feature differences.

## Important distinction
Multi-AZ protects against selected zone failures; it does not by itself provide regional disaster recovery.
