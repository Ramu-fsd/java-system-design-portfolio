# Deployment and Platform Architecture — Review Checklist

Use **Yes / No / N/A** and attach evidence. Numeric thresholds and approval gates must follow organizational policy.

## 1. Source control and CI
- [ ] Branch protections and pull-request reviews are enabled.
- [ ] Build uses approved, pinned JDK/Maven/tool versions.
- [ ] Unit, integration, and contract tests run at appropriate stages.
- [ ] Static analysis and quality gates are enforced.
- [ ] Dependency, license, secret, and source scans are performed.
- [ ] Build metadata links commit, pipeline, and artifact.
- [ ] Build credentials are least-privileged and protected.

## 2. Artifact and container
- [ ] Container base images are trusted, supported, and pinned.
- [ ] Runtime image excludes unnecessary tools and build artifacts.
- [ ] Container runs as non-root where supported.
- [ ] No credentials or environment-specific secrets are embedded.
- [ ] Image is scanned and identified by immutable digest.
- [ ] SBOM and provenance are generated/retained as required.
- [ ] Registry permissions and image promotion are controlled.

## 3. Kubernetes / OpenShift runtime
- [ ] Deployment, Service, Route/Ingress, and namespace/project ownership are clear.
- [ ] Readiness, liveness, and startup probes are configured correctly.
- [ ] CPU/memory requests and limits are evidence-based.
- [ ] Graceful shutdown and connection draining are tested.
- [ ] HPA, PDB, topology spread, and anti-affinity are appropriate.
- [ ] RBAC, service accounts, and NetworkPolicies follow least privilege.
- [ ] Cluster upgrades, node maintenance, and quota limits are planned.

## 4. Configuration and secrets
- [ ] Non-sensitive configuration is externalized.
- [ ] Secrets are held in an approved secret-management system.
- [ ] Secret and certificate rotation is automated and tested.
- [ ] Runtime identity and access are least-privileged.
- [ ] No secrets appear in Git, image layers, logs, or pipeline output.
- [ ] Rotation/reload behavior and failure handling are documented.

## 5. Deployment strategy and compatibility
- [ ] Rolling/blue-green/canary strategy is selected with rationale.
- [ ] Old and new application versions can coexist where required.
- [ ] Database changes use a backward-compatible migration approach.
- [ ] Kafka/event schema compatibility is validated.
- [ ] Feature flags and promotion criteria are documented.
- [ ] Rollback safety considers data writes and external side effects.

## 6. GitOps and infrastructure
- [ ] Desired runtime state is version-controlled.
- [ ] GitOps controller ownership and reconciliation boundaries are clear.
- [ ] CI and GitOps do not compete to overwrite the same state.
- [ ] Terraform state is remote, protected, and locked.
- [ ] Infrastructure plans are reviewed before apply.
- [ ] Provider/module versions and drift management are controlled.
- [ ] Infrastructure and application lifecycle responsibilities are separated.

## 7. AWS / network / resilience
- [ ] Public/private ingress and egress paths are documented.
- [ ] DNS, certificates, WAF/load balancer, and ingress ownership are clear.
- [ ] Availability-zone placement and failure domains are considered.
- [ ] Connectivity to databases, Kafka, Redis, and external systems is tested.
- [ ] Backup, restore, failover, and disaster recovery are exercised.
- [ ] Capacity, quotas, and cost ownership are defined.

## 8. Release verification and operations
- [ ] Pre-deployment approvals and compatibility checks are complete.
- [ ] Smoke tests and synthetic checks run after deployment.
- [ ] Dashboards and alerts cover technical and business outcomes.
- [ ] Promotion stops on defined failure thresholds.
- [ ] Rollback/forward-fix criteria and owners are documented.
- [ ] Deployment version and artifact digest are auditable.
- [ ] Post-release monitoring and reconciliation are defined.

## Review record

| Field | Value |
|---|---|
| Application / platform | |
| Environment | |
| Reviewer | |
| Review date | |
| Deployment strategy | |
| Critical risks | |
| Required approvals | |
| Go-live decision / conditions | |
