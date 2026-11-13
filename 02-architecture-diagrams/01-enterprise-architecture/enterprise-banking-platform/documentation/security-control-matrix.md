# Security Control Matrix

| Boundary | Identity / trust | Enforcement point | Key controls | Evidence / monitoring |
|---|---|---|---|---|
| Browser → IdP | Customer identity | PingFederate / bank IdP | OIDC, PKCE, MFA / risk policy | Authentication audit |
| Browser → API | Customer access token | API Gateway and service | TLS, token validation, throttling, scope and object authorization | API access logs, denied requests |
| Gateway → ROSA ingress | Private network / service endpoint | VPC integration, load balancer, ingress | Private routing, security groups, TLS | Flow logs, ingress metrics |
| Service → service | Workload identity | mTLS / service platform and application | Certificate validation, authorization, NetworkPolicy | Auth failures, certificate expiry |
| Service → database | Service-specific DB identity | DB endpoint and database grants | TLS, least privilege, rotation, encryption at rest | DB audit, connection failures |
| Service → Kafka | Producer / consumer identity | Broker authentication and topic ACL | TLS, ACL, schema validation, payload minimization | Broker audit, denied operations |
| Workload → AWS | Workload IAM identity | AWS IAM / ROSA integration | Short-lived credentials, least privilege | CloudTrail / IAM audit |
| Workload → secrets | Workload identity | Vault policies | Short-lived leases, PKI, audit, rotation | Vault audit and lease metrics |
| Human → platform | Named workforce identity | SSO, OpenShift RBAC, AWS IAM | MFA, privileged access, separation of duties | Admin audit logs |

## Ownership principle

Each control must have an accountable owner: application team, platform team, cloud security, identity team, database team, messaging team or SOC. A control listed in a diagram is not complete until ownership, configuration, monitoring and incident response are defined.
