# Enterprise Security Reference Model

## Security domains
1. Governance, risk and compliance: policy, control ownership, exceptions, evidence and risk acceptance.
2. Identity: workforce, customer, partner, workload and privileged identities.
3. Edge and network: DNS, WAF, ingress, segmentation, egress and private connectivity.
4. Application: secure SDLC, API protection, authorization, validation and abuse prevention.
5. Data and cryptography: classification, encryption, key custody, retention and deletion.
6. Platform and supply chain: hardened images, patching, IaC, CI/CD, runtime controls and admission policies.
7. Detection and response: centralized telemetry, threat detection, incident handling and recovery.

## Reference deployment context
For containerized Java/Spring Boot workloads, ROSA/OpenShift on AWS can provide the application platform. Use OpenShift RBAC, namespaces/projects, network policies, approved ingress, workload identity integration, image governance and platform audit. Do not substitute EKS assumptions into a ROSA design.

## Governance
Every security requirement should have an owner, implementation point, measurable acceptance criterion, test evidence, exception path and review cadence.
