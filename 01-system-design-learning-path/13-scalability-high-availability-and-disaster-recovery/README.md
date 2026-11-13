# 13. Scalability, High Availability and Disaster Recovery

## 1. Purpose

Scalability, availability, and recoverability are related but different architecture qualities:

- **Scalability:** the ability to handle growth in workload while meeting performance and cost objectives.
- **High availability (HA):** the ability to continue providing an agreed level of service despite component or infrastructure failures.
- **Disaster recovery (DR):** the ability to restore service and data after a major disruptive event.

For banking and fintech systems, design these qualities around business journeys. An API may be reachable while payment processing, ledger posting, or settlement is unavailable. Define what “available” means for each capability.

### Learning outcomes

- Compare vertical and horizontal scaling.
- Design stateless services and identify stateful bottlenecks.
- Understand load balancing, autoscaling, and capacity headroom.
- Design multi-AZ and multi-region deployment patterns.
- Explain active-active and active-passive trade-offs.
- Define RTO, RPO, and recovery strategies.
- Plan database replication, failover, backup, and restore.
- Validate resilience through testing and operational exercises.

---

## 2. Scalability fundamentals

### 2.1 Vertical scaling

Increase the resources of an existing instance: CPU, memory, storage, or network capacity.

**Advantages**
- Often simpler for legacy or stateful workloads.
- May require fewer application-level changes.

**Limitations**
- Hardware/instance size has practical limits.
- Larger instances can be more expensive and may create a larger failure domain.
- Scaling may require restart or maintenance depending on the component.

### 2.2 Horizontal scaling

Add more instances and distribute work among them.

**Advantages**
- Supports elastic capacity and redundancy.
- Can improve fault isolation.
- Fits stateless service workloads and container platforms.

**Challenges**
- Requires load distribution and service discovery.
- Shared state, sessions, locks, and database capacity become important.
- More instances do not automatically increase throughput if a downstream dependency is saturated.

### 2.3 Stateless service design

A stateless service does not rely on local process memory as the only copy of business state between requests.

Prefer:
- Durable state in an appropriate database or event store.
- Externalized session state when sessions are required.
- Idempotent APIs and operations.
- Shared configuration and secrets management.
- Graceful handling of pod replacement and rescheduling.

Do not store authoritative ledger balances only in local cache or pod memory.

---

## 3. Capacity planning and bottleneck analysis

A capacity model should connect business demand to resource demand.

### 3.1 Basic calculations

- **Throughput:** requests or transactions processed per unit time.
- **Concurrency approximation:** arrival rate × average time in system (Little's Law, \(L = \lambda W\)).
- **Peak factor:** peak demand divided by average demand.
- **Headroom:** capacity reserved above expected demand for bursts, failover, and growth.

Illustrative example:

- Average traffic: 400 requests/second.
- Peak factor: 3.
- Peak demand: 1,200 requests/second.
- If one pod sustains 150 requests/second at the agreed latency and error objective, the theoretical peak is 8 pods before headroom.
- Add capacity for rollout, pod/node failure, uneven load, and measurement uncertainty.

This is only a starting estimate. Validate sustainable throughput with production-like load tests and include downstream limits.

### 3.2 Find the real bottleneck

Measure the complete request path:
- API gateway and ingress capacity.
- Application CPU, memory, thread pools, and connection pools.
- Database query latency, locks, IOPS, and connection limits.
- Kafka partition count, producer/consumer throughput, and lag.
- Redis throughput, latency, and memory.
- External payment rail or third-party service quotas.

Scaling the application tier may worsen a database bottleneck by creating more concurrent connections.

### 3.3 Load testing

Use a mix of:
- Load test: expected steady and peak traffic.
- Stress test: find the breaking point.
- Spike test: sudden burst.
- Soak test: long-duration memory/resource leaks and degradation.
- Failover test: behavior after loss of a node, AZ, dependency, or region.

Test realistic payloads, data distribution, authentication, downstream latency, and business workflows.

---

## 4. Load balancing and traffic management

A load balancer distributes requests across healthy targets.

Common strategies:
- Round robin.
- Least connections / least outstanding requests.
- Weighted routing.
- Consistent hashing where affinity is required.
- Health-aware routing.

Architectural considerations:
- Health checks must reflect whether a target can safely receive traffic.
- Avoid routing to a pod that is alive but not ready.
- Use connection draining during scale-in and deployment.
- Set idle timeouts and keep-alive behavior consistently across network hops.
- Avoid sticky sessions unless required; they can reduce balancing flexibility.
- Understand client retries and proxy retries to avoid retry amplification.

For multi-region traffic, DNS or global traffic management can direct users to regions, but DNS caching and client behavior mean failover is not always instantaneous.

---

## 5. Autoscaling

### 5.1 Horizontal Pod Autoscaler (HPA)

HPA changes pod replica count based on configured metrics such as CPU, memory, or custom/external metrics.

Consider:
- Minimum and maximum replicas.
- Resource requests, because CPU utilization targets are generally relative to requests.
- Scale-up and scale-down stabilization.
- Startup time and warm-up.
- Metric availability and delay.
- Downstream capacity and connection limits.
- Capacity needed during node failure and deployments.

CPU-only scaling may not react to queue depth or latency. Custom metrics such as Kafka lag or request concurrency can be useful, but require careful control to avoid oscillation.

### 5.2 Cluster autoscaling

Cluster autoscaling adds/removes worker nodes when pods cannot be scheduled or capacity is underused, subject to platform configuration and constraints.

HPA and cluster autoscaling solve different problems:
- HPA changes the number of pods.
- Cluster autoscaling changes available node capacity.

Neither is instantaneous. Maintain enough baseline capacity for critical services and failure scenarios.

---

## 6. High availability: failure domains

### 6.1 Multi-AZ

Deploy service replicas across independent availability zones within a region.

```text
                 Regional Entry Point
                         |
              +----------+----------+
              |                     |
          AZ-A                  AZ-B
       +----------+          +----------+
       | Ingress  |          | Ingress  |
       | Pods     |          | Pods     |
       +----------+          +----------+
              \                 /
               \               /
              Shared / replicated dependencies
```

Benefits:
- Tolerates certain zone-level failures.
- Reduces dependence on a single infrastructure failure domain.

Risks and design questions:
- Is the database also resilient across zones?
- Are Kafka brokers and replicas distributed appropriately?
- Does the service have enough capacity after losing one AZ?
- Are network paths and dependencies truly independent?
- Can a deployment or configuration error affect all zones at once?

### 6.2 Redundancy is end-to-end

Multiple application pods do not create high availability if all pods depend on one database instance, one DNS path, one certificate authority, or one external service.

Create a dependency map and classify each dependency by criticality, redundancy, recovery behavior, and operational owner.

---

## 7. Multi-region architecture

Multi-region designs improve resilience to regional outages but add substantial complexity.

### 7.1 Active-passive

One region serves production traffic; another is ready to take over.

**Advantages**
- Simpler write ownership and data consistency model in many systems.
- Often easier to reason about for strongly consistent financial records.

**Trade-offs**
- Standby capacity and data replication costs.
- Failover time and operational coordination.
- Potential data loss depending on replication mode and failure timing.
- Failback requires careful synchronization and validation.

### 7.2 Active-active

Multiple regions serve traffic concurrently.

**Advantages**
- Can reduce latency for geographically distributed users.
- Both regions may contribute capacity during normal operation.

**Trade-offs**
- Conflict resolution and write ownership.
- Cross-region replication lag and consistency semantics.
- Duplicate processing and idempotency.
- Split-brain risk and failover/failback complexity.
- More difficult testing and operational procedures.

For financial systems, do not choose active-active merely because it sounds more available. Define authoritative write ownership, consistency, ordering, duplicate prevention, and reconciliation.

### 7.3 Pattern selection

| Consideration | Active-passive | Active-active |
|---|---|---|
| Write ownership | Often simpler | Requires explicit strategy |
| Normal traffic | Usually one primary region | Multiple regions |
| Complexity | Lower to moderate | High |
| Failover | Promote standby | Shift/adjust traffic and ownership |
| Data conflicts | Often reduced | Must be designed explicitly |
| Cost | Standby footprint varies | Higher serving capacity may be needed |

---

## 8. RTO and RPO

- **RTO (Recovery Time Objective):** target maximum time to restore a service after disruption.
- **RPO (Recovery Point Objective):** target maximum acceptable data-loss window measured in time.

Illustrative example:
- RTO = 60 minutes.
- RPO = 5 minutes.

This means the recovery plan targets service restoration within one hour and accepts no more than five minutes of data loss under the defined scenario. Actual objectives must be agreed with business, risk, compliance, and operations teams.

Different capabilities may have different targets. A customer profile read service may tolerate a different recovery profile than a ledger posting capability.

### Recovery strategy spectrum

From lower to higher cost/complexity, typical strategies include:
- Backup and restore.
- Pilot light.
- Warm standby.
- Hot standby.
- Multi-site active-active.

The names are used somewhat differently by providers and organizations; document actual capacity, replication, and recovery behavior rather than relying only on the label.

---

## 9. Data protection, replication, and failover

### 9.1 Backups

A backup is useful only if it can be restored.

Design:
- Backup frequency and retention.
- Encryption and access control.
- Immutable/offline protection against destructive events.
- Cross-account or cross-region copies where required.
- Point-in-time recovery where supported.
- Restore testing and evidence.
- Application-consistent backup for multi-component systems.

### 9.2 Replication

Replication can be synchronous or asynchronous.

- **Synchronous replication:** commit acknowledgement depends on replication to another location; can reduce data loss but may add latency and availability trade-offs.
- **Asynchronous replication:** primary acknowledges before remote replication completes; improves latency/decoupling but introduces a replication-lag window and potential data loss during abrupt failure.

Understand the actual database technology's guarantees and failure modes. Do not assume a replica is automatically a valid writable primary.

### 9.3 Database failover

A safe failover process should:
1. Detect and confirm primary failure.
2. Prevent two writers from becoming active (fencing).
3. Select an eligible replica based on data freshness and policy.
4. Promote according to the database's supported procedure.
5. Redirect clients and refresh connection pools safely.
6. Validate application writes and data consistency.
7. Reconcile uncertain/in-flight transactions.
8. Re-establish redundancy and monitor replication.

Avoid manual DNS changes as the only failover mechanism unless the design explicitly accounts for TTLs, client caches, and connection behavior.

---

## 10. Banking example: payment platform across regions

```text
                         Global Traffic Manager
                           /              \
                          /                \
                 Region A (Primary)   Region B (Recovery)
                 ------------------   -------------------
                 API / Ingress        API / Ingress
                 Payment Services     Payment Services
                 Kafka Cluster        Kafka / DR strategy
                 Ledger Database      Replicated database
                          \              /
                           \            /
                       External payment rails
```

This is a conceptual diagram. A real design must specify whether Region B is active, warm, or cold; how data is replicated; and which region owns writes.

### Important payment questions

- Which region is authoritative for a ledger account?
- How are duplicate requests prevented during client retry or regional failover?
- What happens to requests accepted in Region A but not yet published to Kafka?
- How are consumer offsets and in-flight events recovered?
- How is external-rail submission status determined after a timeout?
- How are ledger entries and settlement files reconciled after recovery?
- How is split-brain prevented?
- Who authorizes failover and failback?

For money movement, an API response timeout can leave the outcome unknown. Use durable transaction state, idempotency keys, status inquiry, and reconciliation before retrying uncertain operations.

### Example recovery sequence

1. Regional health signals indicate a major outage.
2. Incident command confirms scope and invokes the approved DR plan.
3. Traffic is shifted according to the documented routing procedure.
4. The database recovery process establishes a single authoritative writer.
5. Messaging recovery restores the approved event-processing position.
6. Services start in dependency order and pass readiness/smoke checks.
7. Business controls verify ledger integrity and reconcile in-flight payments.
8. Traffic is increased gradually while monitoring technical and business SLIs.
9. The team restores redundancy and plans controlled failback.

Do not claim recovery solely because the web endpoint responds.

---

## 11. Resilience testing and DR exercises

Test failure modes deliberately in a controlled environment:
- Pod termination and node loss.
- Availability-zone disruption where feasible.
- Database primary failover.
- Kafka broker failure and consumer restart.
- Redis failover.
- Network latency, packet loss, and dependency timeout.
- Regional traffic shift.
- Backup restore and point-in-time recovery.
- Certificate or credential rotation.
- Recovery of in-flight financial workflows.

For every exercise, define:
- Hypothesis and scope.
- Safety controls and abort criteria.
- Expected user impact.
- Observability and evidence.
- Measured recovery time and data-loss window.
- Reconciliation requirements.
- Follow-up actions and owners.

Chaos engineering is not random production breakage. It is a controlled method to test explicit resilience hypotheses.

---

## 12. Architect-level interview questions

1. How do you design a Spring Boot platform to scale from 500 to 5,000 requests per second?
2. Why might adding pods reduce overall system throughput?
3. Explain Little's Law and how you use it in capacity planning.
4. How do HPA and cluster autoscaling differ?
5. Design an application that survives one availability-zone failure.
6. Compare active-active and active-passive for a banking ledger.
7. Explain RTO and RPO with a concrete recovery scenario.
8. How do you prevent split-brain during database failover?
9. What is the difference between synchronous and asynchronous replication?
10. How do you recover Kafka consumers and in-flight payment events after a regional outage?
11. How would you validate a DR plan rather than merely document it?
12. What must be reconciled before declaring a payment platform recovered?

### Strong answer structure

1. Business criticality and workload assumptions.
2. Failure domains and dependency map.
3. Capacity model and scaling controls.
4. Data consistency and write ownership.
5. RTO/RPO and recovery architecture.
6. Failover/failback runbooks.
7. Observability, testing, and reconciliation.
8. Cost and operational trade-offs.

---

## 13. Hands-on exercises

1. Estimate pod count for a payment API at average and peak load, including AZ failure headroom.
2. Draw a multi-AZ OpenShift architecture and identify every shared dependency.
3. Compare active-passive and active-active for a ledger service.
4. Define RTO/RPO for payment acceptance, ledger posting, reporting, and notification separately.
5. Write a database failover runbook including fencing and validation.
6. Design a Kafka recovery approach for consumer offsets and duplicate event handling.
7. Build a DR exercise plan with success criteria and abort conditions.
8. Explain how to reconcile transactions with unknown outcomes after a regional outage.

## 14. Key architect takeaways

- Scale the bottleneck, not merely the application tier.
- Horizontal scaling requires statelessness, safe concurrency, and downstream capacity.
- HA must cover the full dependency chain and failure domains.
- Multi-region architecture introduces consistency, ownership, and operational complexity.
- RTO and RPO are business decisions translated into technical design.
- Backups and replicas must be tested through actual recovery exercises.
- Financial recovery includes reconciliation and proof of business correctness.
