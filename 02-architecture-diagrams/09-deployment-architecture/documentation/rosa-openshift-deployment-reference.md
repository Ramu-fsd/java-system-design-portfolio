# ROSA / OpenShift Deployment Reference

## Workload objects
- Deployment/DeploymentConfig as supported by the chosen OpenShift version and operating model.
- Pods scheduled onto worker nodes with resource requests and limits.
- Services for stable in-cluster service discovery.
- Routes and/or Kubernetes Ingress for external HTTP exposure, depending on platform configuration.
- HPA for replica scaling; cluster/node autoscaling is a separate capacity layer.
- ConfigMaps for non-sensitive configuration and Secrets/Vault integration for sensitive values.

## Operational practices
Define readiness, liveness and startup probes; graceful shutdown; disruption budgets; topology spread/anti-affinity; resource quotas; namespace RBAC; network policies; image policy; and rolling update strategy.

## AWS integration
ROSA runs OpenShift on AWS. Design VPC/subnet, load balancer, DNS, private connectivity, IAM integration, storage classes and cluster operations according to the actual ROSA deployment mode. Do not describe this as EKS.
