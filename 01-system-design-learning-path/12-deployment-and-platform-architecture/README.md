# 12. Deployment and Platform Architecture

## 1. Purpose

Deployment architecture describes how application code moves from source control into reliable, secure, observable runtime environments. A Solution Architect must understand not only how a service is deployed, but also how releases are verified, rolled back, secured, scaled, and operated.

This module uses an enterprise banking/fintech context and examples involving Java 21, Spring Boot, containers, Kubernetes/OpenShift (including OpenShift on AWS/ROSA), Jenkins, Bitbucket, Terraform, AWS, and Vault.

### Learning outcomes

- Design an end-to-end CI/CD pipeline.
- Explain container image creation, scanning, promotion, and deployment.
- Understand Kubernetes/OpenShift workload and networking primitives.
- Compare rolling, blue-green, and canary releases.
- Apply GitOps and Infrastructure as Code principles.
- Design configuration, secret, and certificate delivery.
- Define deployment verification, rollback, and disaster-recovery practices.
- Discuss platform trade-offs in architect-level interviews.

---

## 2. Reference deployment architecture

```text
Developer
   |
   v
Bitbucket Git Repository
   |
   v
Pull Request / Code Review
   |
   v
Jenkins CI Pipeline
   |-- Compile / Maven tests
   |-- Static analysis
   |-- Dependency and secret scanning
   |-- Build container image
   |-- Image vulnerability scan
   |-- Generate SBOM / provenance
   |
   v
Container Registry
   |
   v
Release Promotion / Approval
   |
   v
Deployment Pipeline or GitOps Controller
   |
   v
OpenShift on AWS (ROSA)
   |-- Deployment / ReplicaSets / Pods
   |-- Services
   |-- Routes / Ingress
   |-- ConfigMaps / Secrets
   |-- HPA / resource requests and limits
   |
   v
Health checks + smoke tests + telemetry
```

A useful separation is:

- **CI (Continuous Integration):** validate and package source changes.
- **CD (Continuous Delivery/Deployment):** promote and deploy an approved artifact.
- **Platform:** provide the runtime, networking, security, scaling, and operational controls.

The exact division between Jenkins and a GitOps controller depends on organizational standards. Avoid allowing multiple systems to continuously overwrite the same deployment state.

---

## 3. CI pipeline design

A typical Java/Spring Boot pipeline:

1. Checkout a specific commit from Bitbucket.
2. Verify branch and pull-request policies.
3. Compile with the approved JDK and Maven version.
4. Run unit tests and publish test reports.
5. Run static analysis and quality gates.
6. Run dependency, license, and secret scans.
7. Run integration/contract tests where appropriate.
8. Package the application.
9. Build a container image.
10. Scan the image and generate a software bill of materials (SBOM).
11. Sign or attest the artifact where supported.
12. Publish the immutable image to a trusted registry.

### Pipeline principles

- Build once and promote the same immutable artifact across environments.
- Pin base images and dependencies; update them through controlled maintenance.
- Do not embed environment-specific URLs, credentials, or certificates in the image.
- Fail the pipeline for defined critical quality/security gate violations.
- Keep build credentials short-lived and least-privileged where possible.
- Separate build-time secrets from runtime secrets.
- Record commit, build, artifact digest, scan results, and deployment version.

### Example Jenkinsfile (illustrative)

```groovy
pipeline {
  agent any

  tools {
    jdk 'jdk21'
    maven 'maven3'
  }

  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }

    stage('Build and Test') {
      steps {
        sh 'mvn -B clean verify'
      }
    }

    stage('Static Analysis') {
      steps {
        // Invoke the organization's approved quality scanner.
        echo 'Run static analysis and enforce quality gate'
      }
    }

    stage('Build Image') {
      steps {
        // Use a controlled image build tool and immutable tag/digest.
        echo 'Build container image'
      }
    }

    stage('Scan and Publish') {
      steps {
        echo 'Scan image, generate SBOM, then publish approved artifact'
      }
    }
  }

  post {
    always {
      junit 'target/surefire-reports/*.xml'
    }
  }
}
```

This is a pipeline skeleton, not a ready-to-run production pipeline. Replace illustrative steps with approved scanners, registry credentials, image-building tools, and deployment controls.

---

## 4. Container image design

### Good image practices

- Use a supported, minimal, trusted base image.
- Run as a non-root user.
- Keep the image immutable and identify it by digest for deployment.
- Exclude source-control metadata, local build caches, test reports, and secrets.
- Use multi-stage builds when they reduce the runtime image safely.
- Set JVM/container memory behavior deliberately and validate it under load.
- Expose only required ports.
- Define graceful shutdown behavior.
- Rebuild regularly to consume security updates.

### Example multi-stage Dockerfile

```dockerfile
# Illustrative only: pin approved base image versions/digests in production.
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /workspace/target/*.jar app.jar
USER 10001
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "/app/app.jar"]
```

Consider whether the build should run tests in the image stage or rely on the preceding CI stage. Avoid using `latest` as a release identifier. A tag can be useful for humans, but the image digest provides immutable identity.

---

## 5. Kubernetes and OpenShift fundamentals

| Resource | Responsibility |
|---|---|
| Pod | Smallest deployable runtime unit; contains one or more containers |
| Deployment | Declares desired replicas and manages ReplicaSets/rollouts |
| ReplicaSet | Maintains the requested number of pod replicas |
| Service | Stable virtual endpoint for a set of pods |
| Route / Ingress | Exposes HTTP(S) traffic into the cluster |
| ConfigMap | Non-secret configuration |
| Secret | Sensitive configuration data; protect access and encryption at rest |
| HPA | Adjusts replica count based on configured metrics |
| PDB | Limits voluntary disruptions to preserve availability |
| Namespace / Project | Logical isolation and resource organization |
| NetworkPolicy | Controls permitted pod-to-pod network flows |
| StatefulSet | Workload controller for stable identities/storage needs |
| Job / CronJob | Run-to-completion and scheduled workloads |

OpenShift adds platform capabilities and policies around Kubernetes, including Routes, integrated developer workflows, security constraints, and operator-based lifecycle management. Exact features depend on the OpenShift version and cluster configuration.

### Deployment configuration considerations

- Use readiness, liveness, and startup probes for different purposes.
- Set CPU and memory requests/limits based on measurement.
- Configure graceful termination and sufficient termination grace periods.
- Use anti-affinity/topology spread where appropriate to reduce correlated failure.
- Use PDBs for voluntary disruptions, but understand that PDBs do not guarantee application availability.
- Configure autoscaling with realistic metrics and downstream capacity limits.
- Restrict service accounts and RBAC to least privilege.
- Use NetworkPolicies and approved ingress/egress controls.
- Ensure pod disruption, node maintenance, and zone failure are included in resilience tests.

---

## 6. Configuration and secrets

### Configuration

Use environment-specific external configuration rather than rebuilding an image for each environment. Keep non-sensitive settings in ConfigMaps or an approved configuration service.

Examples:
- Service endpoint and feature settings.
- Connection pool size and timeout.
- Kafka topic names and consumer concurrency.
- Logging level and sampling configuration.

### Secrets and certificates

- Store credentials and private keys in an approved secret manager such as HashiCorp Vault or a managed cloud secret service.
- Authenticate workloads using workload identity or short-lived credentials where supported.
- Apply least privilege, audit access, and rotate secrets/certificates.
- Avoid storing plaintext secrets in Git, container layers, pipeline logs, or ordinary ConfigMaps.
- Define renewal and reload behavior for certificates and credentials.
- Verify that secret rotation does not interrupt active connections or cause synchronized reconnect storms.

A Kubernetes Secret is an API object, not a complete secrets-management strategy by itself. Apply encryption at rest, RBAC, audit, external secret integration, and rotation controls according to platform policy.

---

## 7. Deployment strategies

### 7.1 Rolling deployment

Gradually replace old pods with new pods.

**Advantages:** simple, native support, no need for a second full environment.

**Risks:** old and new versions coexist; APIs and events must remain compatible during rollout.

Use readiness checks, max surge/unavailable settings, and backward-compatible database changes.

### 7.2 Blue-green deployment

Run two production-capable environments or stacks. Route traffic to the new environment after verification.

**Advantages:** fast traffic switch and clear rollback path.

**Risks:** additional capacity/cost; data and schema compatibility still matter; rollback may be unsafe after irreversible writes.

### 7.3 Canary deployment

Send a small percentage of traffic to the new version, evaluate health and business metrics, then increase gradually.

**Advantages:** limits exposure and validates with production traffic.

**Risks:** requires reliable traffic control, representative metrics, sufficient traffic, and automated/manual promotion criteria.

### Comparison

| Strategy | Capacity overhead | Exposure control | Typical use |
|---|---:|---|---|
| Rolling | Low | Gradual pod replacement | Standard compatible releases |
| Blue-green | High | Switch between environments | High-confidence cutover and rapid traffic reversal |
| Canary | Variable | Percentage-based | Risk-managed releases for critical services |

No strategy automatically solves database migration, message compatibility, or business-state rollback.

---

## 8. Database and event compatibility during releases

Use expand-and-contract migration:

1. **Expand:** add backward-compatible columns/tables/indexes or new event fields.
2. Deploy code that can work with old and new representations.
3. Migrate/backfill data safely.
4. Switch reads/writes when verified.
5. **Contract:** remove old structures only after all consumers and rollback windows no longer require them.

For Kafka:
- Evolve schemas compatibly according to the schema registry policy.
- Support old/new producer-consumer combinations during rollout.
- Avoid changing partitioning keys casually; it can affect ordering and distribution.
- Use idempotent consumers and replay-safe processing.
- Define how old application versions behave with new event fields.

A code rollback is not necessarily a data rollback. Design migrations and events for coexistence.

---

## 9. GitOps and Infrastructure as Code

### GitOps principles

- Desired deployment state is stored declaratively in Git.
- Changes are reviewed and version-controlled.
- A controller reconciles actual cluster state with approved desired state.
- Drift is detected and corrected according to policy.
- Promotion between environments is auditable.

A typical pattern:

```text
Application repository
   |
CI builds and scans image
   |
Image registry (immutable digest)
   |
Update environment configuration repository
   |
Pull request / approval
   |
GitOps controller
   |
OpenShift cluster reconciles desired state
```

Jenkins can build and test the application while a GitOps controller deploys declarative manifests. Define one owner for each state transition to avoid competing deployment controllers.

### Infrastructure as Code (Terraform)

Use Terraform for infrastructure lifecycle where it is the chosen standard:
- VPCs, subnets, routing, security groups.
- Load balancers, DNS integration, storage, IAM roles.
- Managed platform/cluster infrastructure where supported.
- Shared infrastructure dependencies.

Operational controls:
- Remote state with locking and restricted access.
- Separate state boundaries for environments/components.
- Review plans before apply.
- Pin provider/module versions and test upgrades.
- Never commit credentials or state files containing secrets.
- Detect and manage drift.
- Protect destructive changes with approval and policy checks.

Do not use Terraform as a replacement for every application deployment mechanism. Separate infrastructure provisioning from application release where that improves ownership and safety.

---

## 10. AWS and OpenShift platform considerations

For OpenShift on AWS / ROSA, an illustrative application path may be:

```text
Browser / Client
   |
DNS (enterprise DNS / Route 53 as applicable)
   |
WAF / Load Balancer / approved ingress
   |
OpenShift Router / Route
   |
Kubernetes Service
   |
Spring Boot Pods
   |
Database / Kafka / Redis / external services
```

The actual path depends on whether the cluster is public or private, ingress configuration, load-balancer type, network topology, and enterprise security controls.

Architectural decisions to document:
- Public versus private cluster endpoints.
- Ingress and egress controls.
- Availability-zone placement and failure domains.
- Cluster upgrade and node maintenance strategy.
- Storage classes and persistent-volume behavior.
- Identity federation, IAM integration, and workload permissions.
- Network connectivity to databases, Kafka, and on-premises systems.
- DNS ownership and certificate lifecycle.
- Backup, restore, and disaster-recovery responsibilities.
- Cost allocation, quotas, and capacity headroom.

---

## 11. Release verification and rollback

### Pre-deployment

- Approved change, artifact digest, scan results, and deployment plan.
- Database/event compatibility confirmed.
- Capacity and dependency readiness checked.
- Feature flags and rollback criteria documented.
- Stakeholders and support teams informed where required.

### During deployment

- Observe rollout progress and pod readiness.
- Run smoke tests and synthetic checks.
- Compare error rate, latency, saturation, and business outcomes.
- Verify critical dependency connectivity.
- Stop promotion automatically or manually when defined thresholds are breached.

### After deployment

- Confirm intended version is running.
- Verify key customer journeys and business invariants.
- Monitor for delayed failures, consumer lag, and settlement impact.
- Record deployment metadata and outcome.

### Rollback decision

Rollback when the new version causes unacceptable impact and rollback is safe. Consider:
- Schema compatibility and data writes.
- In-flight requests and asynchronous messages.
- Feature-flag state.
- External side effects.
- Whether a forward fix is safer than reverting.

For financial workflows, reconciliation may be required even after application rollback.

---

## 12. Deployment security and software supply chain

- Protect source repositories and require peer review.
- Use branch protections and signed/verified commits where required.
- Scan dependencies, source, container images, and infrastructure plans.
- Generate and retain SBOMs.
- Verify image provenance and signatures before deployment where supported.
- Restrict registry write/read permissions.
- Use short-lived pipeline credentials.
- Separate duties for code approval, production promotion, and privileged infrastructure changes.
- Maintain an auditable record from source commit to production image digest.
- Patch base images and dependencies on a defined cadence.

Security scanning is a control, not proof that an artifact is vulnerability-free. Define risk acceptance and remediation ownership.

---

## 13. Architect-level interview questions

1. Design a CI/CD pipeline for a Java 21 Spring Boot service deployed to OpenShift on AWS.
2. How would you promote the same artifact from development to production?
3. Explain rolling, blue-green, and canary deployment trade-offs.
4. How do you perform a database schema change without downtime?
5. How would you integrate Jenkins with a GitOps workflow?
6. What should be provisioned using Terraform versus Kubernetes manifests?
7. How do you manage Vault secrets and certificate rotation for pods?
8. How do readiness and liveness probes affect rollout safety?
9. What happens when a deployment succeeds but Kafka consumer lag rises?
10. How do you roll back when the new release has already written data?
11. How would you secure the software supply chain?
12. How do you design multi-AZ availability and disaster recovery for an OpenShift workload?

### Answer structure

1. State assumptions and business criticality.
2. Draw the source-to-runtime flow.
3. Explain artifact immutability and promotion.
4. Cover security and identity.
5. Explain deployment strategy and compatibility.
6. Define verification, observability, and rollback.
7. Discuss failure modes, operational ownership, and trade-offs.

---

## 14. Hands-on exercises

1. Draw a Jenkins-to-OpenShift CI/CD architecture for a Spring Boot service.
2. Write a Dockerfile for a Java 21 application and explain each security choice.
3. Create a Kubernetes Deployment and Service manifest for a stateless API.
4. Define readiness, liveness, and startup probes with realistic behavior.
5. Compare rolling, blue-green, and canary for a payment service.
6. Design an expand-and-contract database migration.
7. Draw a GitOps flow using an application repository and environment configuration repository.
8. Define Terraform state, module, and approval boundaries for shared AWS infrastructure.
9. Create a release verification and rollback runbook.
10. Explain how a Vault credential rotation reaches running pods without exposing secrets.

## 15. Key architect takeaways

- Build once; promote the same immutable artifact.
- Separate CI, release orchestration, GitOps reconciliation, and infrastructure provisioning responsibilities.
- Design for compatibility across application, database, and event versions.
- Make security and software supply-chain controls part of the pipeline.
- Choose rollout strategy based on risk, traffic control, capacity, and rollback safety.
- Verify business outcomes after deployment, not only pod readiness.
- Treat rollback, reconciliation, and recovery as first-class release capabilities.
