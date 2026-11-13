# Solution Architect — Security Interview Guide

## 1. How would you secure a public banking API?
Discuss WAF, OAuth/OIDC, JWT validation, API throttling, object-level authorization, idempotency, audit, service identity, mTLS where appropriate, secrets management and SIEM.

## 2. Is JWT validation sufficient for authorization?
No. Validate token cryptography and claims, then enforce resource and business permissions in the application or policy layer.

## 3. How do you implement mTLS?
Establish CA ownership, workload identity mapping, automated issuance/renewal, trust bundle distribution, SAN policy, revocation, TLS termination boundaries and operational drills.

## 4. How do you rotate Vault secrets without downtime?
Use dynamic/overlapping credentials, consumer refresh behavior, staged rollout, health verification, old credential revocation and audit evidence.

## 5. How do you secure ROSA/OpenShift workloads?
Cover RBAC, namespace isolation, network policies, service accounts/workload identity, image provenance/scanning, secrets integration, admission controls, audit and runtime monitoring.

## 6. What is zero trust?
An approach that continuously evaluates identity, context and policy for each access; network location alone does not confer trust.

## 7. How do you respond to a leaked credential?
Scope access and impact, revoke/rotate, contain affected workloads, inspect audit trails, assess data/transaction integrity, restore trusted state and complete lessons learned.

## 8. How do you balance security and latency?
Use risk-based controls, local key caching with safe refresh, efficient policy evaluation, connection reuse and measured performance testing without weakening critical authorization.
