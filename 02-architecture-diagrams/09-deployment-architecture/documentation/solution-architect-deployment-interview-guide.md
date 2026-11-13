# Solution Architect — Deployment Architecture Interview Guide

## 1. Explain a CI/CD pipeline for Java microservices.
Cover Bitbucket PR, Jenkins build/test, quality and security checks, immutable container image, registry, environment promotion, deployment to ROSA and post-deploy health checks.

## 2. How do you deploy to ROSA?
Explain image registry, deployment manifests/Helm, namespace/project, Deployment, Service, Route/Ingress, probes, resource requests/limits, HPA, RBAC and network policies. Clarify ROSA is OpenShift on AWS, not EKS.

## 3. Jenkins versus GitOps?
Jenkins commonly handles CI and can initiate release changes. GitOps continuously reconciles declarative desired state from Git. Define a single owner for cluster resource mutation.

## 4. Blue-green versus canary?
Blue-green switches between two complete environments; canary gradually shifts a percentage of traffic. Compare cost, traffic control, detection confidence and rollback.

## 5. How do you avoid downtime during schema changes?
Use expand-and-contract migrations and backward-compatible application/event contracts. Separate schema deployment from destructive cleanup.

## 6. How do you secure Terraform?
Protect remote state, locking and access; scope cloud identity; scan IaC; review plans; require approval; avoid secrets in state and source control.

## 7. What can go wrong with HPA?
Scaling can be limited by partition count, database connection pools, downstream quotas, startup time, node capacity and cold caches. Scale on meaningful signals and load-test.

## 8. Which deployment metrics do you track?
Deployment frequency, lead time, change failure rate, recovery time, rollout duration, error/latency change, replica availability and rollback frequency.
