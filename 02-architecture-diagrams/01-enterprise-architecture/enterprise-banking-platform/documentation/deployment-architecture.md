# Production Deployment Architecture

## 1. Purpose and assumptions

This is an illustrative deployment topology for the Enterprise Banking Platform case study. It is not a prescriptive AWS reference deployment. Validate the exact topology against the selected ROSA deployment model, AWS region, API Gateway type, network standards, managed-service availability and bank security controls.

Assumptions:
- Customer-facing React assets are hosted separately from backend compute.
- Backend services run on Red Hat OpenShift Service on AWS (ROSA).
- Application workloads use private networking.
- Database, cache and Kafka services are managed or operated on separately governed infrastructure.
- The design spans at least two availability zones; three AZs may be selected where the service topology and regional offering support it.

## 2. Traffic paths

### Static web path
1. Customer resolves the application domain using the bank's DNS service (Route 53 in this example).
2. CloudFront serves React static assets from a private S3 origin using Origin Access Control.
3. AWS WAF can protect the CloudFront distribution with managed rules and rate-based controls.

### API path
1. Browser sends HTTPS API request with an OAuth 2.0 / OIDC access token.
2. AWS WAF protects the API entry point where associated.
3. API Gateway applies API-level authentication integration, throttling, request validation and routing.
4. API Gateway reaches the private application entry using a supported private integration pattern (for example, VPC Link with a compatible load-balancer target for the selected API Gateway type).
5. The internal load-balancer / ROSA ingress routes to the correct service.
6. The service validates business authorization and invokes other services or data stores according to ownership boundaries.

**Important:** API Gateway private integration target support differs by API Gateway product and configuration. Confirm whether the selected REST API or HTTP API integration supports the chosen ALB/NLB/Cloud Map target. Do not assume API Gateway can directly forward to any arbitrary internal ALB.

### Authentication
The browser authenticates with the bank identity provider using an approved OAuth 2.0 / OIDC browser flow, typically Authorization Code with PKCE. The API receives an access token. The gateway performs configured token validation, while services enforce resource-level authorization. Do not store client secrets in browser code.

## 3. Network segmentation

| Zone | Typical resources | Controls |
|---|---|---|
| Public edge subnets | Internet-facing load balancer resources only when required by the topology | WAF, security groups, restricted listener exposure |
| Private application subnets | ROSA worker nodes and internal service entry | No direct inbound internet access; controlled ingress and egress |
| Private data subnets | PostgreSQL, Redis and other data services | Only approved application identities / security groups can connect |
| Management / shared services | Observability, secrets, registry connectivity as applicable | Separate administrative access, private endpoints and audit |

Use private endpoints for AWS services where supported and appropriate. Restrict outbound traffic using controlled egress, NAT or approved egress gateways and firewall policy. ROSA control-plane and infrastructure networking requirements must follow the selected ROSA deployment model.

## 4. ROSA workload topology

- Spread worker capacity across availability zones according to the ROSA architecture.
- Deploy stateless Spring Boot services using Kubernetes Deployments.
- Configure readiness, liveness and startup probes appropriately.
- Set CPU/memory requests and limits based on measured load.
- Use PodDisruptionBudgets and topology spread constraints / anti-affinity for critical replicas.
- Use HPA for stateless services; use workload-specific metrics such as Kafka consumer lag only with a carefully designed scaling policy.
- Use separate namespaces and service accounts with least privilege.
- Apply NetworkPolicies where supported by the cluster networking configuration.
- Keep secrets out of manifests and container images.

## 5. Data and messaging placement

### PostgreSQL
Use a supported highly available PostgreSQL deployment, such as a managed Multi-AZ offering where it meets requirements. Define backup, point-in-time recovery, encryption, connection limits, failover behavior and tested restore procedures. Ledger data requires strict durability and transaction guarantees.

### Oracle
Treat Oracle as an existing core-banking dependency in this reference design. Connect through a dedicated adapter and approved private network path. Define connection pooling, timeout, retry, circuit-breaker and reconciliation behavior.

### Kafka
Amazon MSK or an approved Kafka platform can provide broker operations. Design topic replication, partition count, in-sync replica policy, retention, ACLs, TLS, quotas, schema compatibility and disaster recovery. Keep producer and consumer identities separate. The outbox relay publishes committed business events; consumers must be idempotent.

### Redis
Use Redis / ElastiCache for disposable cache data only. Define TTL, eviction, failover and cache invalidation strategy. Never make Redis the authoritative ledger store.

## 6. Availability and resilience

- Place application replicas across multiple AZs.
- Ensure the selected load balancer, ingress and cluster topology support the intended AZ failure model.
- Use Multi-AZ database capabilities and test failover behavior.
- Select Kafka replication and acknowledgement settings based on the required durability and latency trade-off.
- Apply bounded timeouts, retries with exponential backoff and jitter, circuit breakers and bulkheads.
- Avoid retry storms and cascading failures.
- Define graceful degradation for non-critical functions such as notifications.
- Establish a region-level DR strategy separately; Multi-AZ is not regional disaster recovery.

## 7. CI/CD deployment flow

1. Developer pushes code to Bitbucket and opens a pull request.
2. Jenkins runs Maven build, unit tests, static analysis and dependency checks.
3. Build a container image and scan it for vulnerabilities and policy compliance.
4. Publish an immutable image digest to an approved registry.
5. Deploy to a non-production ROSA namespace using approved manifests / Helm or GitOps workflow.
6. Run integration, contract, smoke and security tests.
7. Promote the same image digest through controlled environments with approvals.
8. Use rolling or canary deployment with readiness gates and rollback criteria.
9. Record deployment identity, artifact digest, approvals and test evidence.

Do not rebuild a different image for each environment. Promote the same immutable artifact and inject environment configuration securely at deployment time.

## 8. Security controls

- TLS at public endpoints; service-to-service mTLS where required by the trust model.
- Least-privilege IAM roles and OpenShift service accounts.
- Vault or approved secrets manager for credentials and certificate lifecycle.
- KMS/HSM controls for encryption keys according to bank policy.
- Private database and broker endpoints.
- Kafka TLS, SASL / supported authentication mechanism, topic ACLs and audit.
- Container image signing / provenance and admission controls where available.
- Mask personal and financial data in logs.
- Separate duties for code changes, production approval and key administration.

A general public browser session normally uses server-authenticated HTTPS. Client-certificate mTLS for retail browsers is not assumed; it requires managed-device enrollment and certificate lifecycle design.

## 9. Observability and operations

Collect:
- RED metrics: request rate, errors and duration.
- JVM metrics: heap, GC, CPU, thread / virtual-thread behavior.
- Kubernetes metrics: pod readiness, restarts, throttling, HPA and node pressure.
- Database metrics: connections, locks, slow queries, replication and failover events.
- Kafka metrics: consumer lag, under-replicated partitions, broker health and publish errors.
- Business metrics: transfer acceptance, posting, rejection, reversal and reconciliation exceptions.

Propagate W3C trace context across HTTP and Kafka headers. Use correlation IDs and stable transfer IDs in logs without exposing sensitive data. Define service-level indicators and objectives with business owners.

## 10. RTO / RPO and disaster recovery

Set RTO and RPO per capability based on business impact and regulatory obligations. Define:
- backup frequency and retention;
- point-in-time recovery;
- database replication and promotion;
- Kafka replication / mirroring strategy;
- secret and certificate recovery;
- DNS and traffic cutover;
- dependency availability in the recovery region;
- reconciliation after failover;
- regular game days and evidence of successful restore tests.

Do not claim a particular RTO/RPO from the diagram alone. These are measured and approved operational commitments.
