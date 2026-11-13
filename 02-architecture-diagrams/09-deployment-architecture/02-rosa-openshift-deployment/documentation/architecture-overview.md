# Architecture Overview — ROSA and OpenShift Deployment Architecture

## Objective
A container platform deployment architecture for Java/Spring Boot microservices running on Red Hat OpenShift Service on AWS (ROSA), covering projects, deployments, services, routes, ingress, autoscaling and platform security.

## End-to-end flow
Jenkins builds and scans a container image, publishes it to an approved registry and updates the deployment configuration. ROSA schedules pods across worker nodes. Services provide stable in-cluster discovery; Routes/Ingress expose approved endpoints. Readiness/liveness probes, resource requests/limits, HPA and disruption controls support reliable operations.

## Main components
- Source control and protected branch / pull request workflow.
- CI runner and quality/security validation.
- Immutable artifact or container image repository.
- Release configuration and approval workflow.
- Target runtime platform and deployment controller.
- Secrets/configuration provider and observability platform.

## Ownership boundaries
Identify application team, platform team, security team and release approver responsibilities. Document who owns cluster/platform upgrades, application deployment, runtime configuration, secrets, incident response and rollback.
