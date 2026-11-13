# ROSA and OpenShift Deployment Architecture

A container platform deployment architecture for Java/Spring Boot microservices running on Red Hat OpenShift Service on AWS (ROSA), covering projects, deployments, services, routes, ingress, autoscaling and platform security.

## Included assets
- `diagrams/high-level-deployment-architecture.drawio` — editable deployment topology.
- `diagrams/pipeline-and-runtime-flow.drawio` — editable delivery/runtime flow.
- `mermaid/high-level-deployment-architecture.mmd` — text-based architecture.
- `mermaid/deployment-or-release-flow.mmd` — sequence view.
- `documentation/` — overview, pipeline/deployment controls, security, NFRs, operations and ADRs.

## Architecture summary
Jenkins builds and scans a container image, publishes it to an approved registry and updates the deployment configuration. ROSA schedules pods across worker nodes. Services provide stable in-cluster discovery; Routes/Ingress expose approved endpoints. Readiness/liveness probes, resource requests/limits, HPA and disruption controls support reliable operations.

## Key principle
This case study targets ROSA/OpenShift on AWS, not EKS. Distinguish OpenShift Route, Kubernetes Service, router/ingress and AWS load balancer responsibilities for the chosen cluster configuration.
