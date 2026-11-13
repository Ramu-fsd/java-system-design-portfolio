# 01 — System Design Fundamentals

This module establishes a repeatable method for designing production-grade systems. The examples use an enterprise banking platform, but the methods apply to commerce, insurance, fintech, and other distributed systems.

## Learning objectives

By completing this module, you should be able to:

- Convert an ambiguous business problem into functional and non-functional requirements.
- Identify users, actors, critical journeys, system boundaries, and external dependencies.
- Estimate traffic, storage, bandwidth, concurrency, and capacity with explicit assumptions.
- Choose an appropriate architecture style and explain its trade-offs.
- Design for availability, scalability, security, performance, consistency, and operability.
- Communicate an HLD clearly and defend decisions in a Solution Architect interview.

## 1. A repeatable system-design workflow

Use this sequence for every design exercise:

1. **Clarify the problem** — business objective, users, scope, exclusions, geography, channels.
2. **Define functional requirements** — the capabilities the system must provide.
3. **Define NFRs** — availability, latency, throughput, durability, RPO/RTO, security, compliance.
4. **Estimate scale** — users, requests per second, peak factor, data growth, retention.
5. **Define APIs and data** — key operations, contracts, entities, ownership, access patterns.
6. **Draw the HLD** — clients, edge, application services, data stores, messaging, integrations.
7. **Deep-dive critical flows** — synchronous path, asynchronous path, failure and retry behavior.
8. **Evaluate trade-offs** — consistency vs availability, SQL vs NoSQL, sync vs async, cost vs resilience.
9. **Address production readiness** — deployment, observability, security, capacity, DR, support.
10. **Summarize decisions and risks** — assumptions, alternatives rejected, unresolved questions.

Do not start by choosing Kafka, Kubernetes, or a database. Start with the business problem and workload.

## 2. Banking example: account balance and payment initiation

### Functional requirements

- A customer can authenticate and view eligible accounts.
- A customer can retrieve a balance.
- A customer can initiate a domestic payment.
- The system validates account status, limits, beneficiary, and available funds.
- The system returns a payment reference and current processing status.
- The customer can query payment status and receive notifications.

### Non-functional requirements (illustrative targets)

These are sample design targets, not claims about a real bank. Confirm targets with product, risk, security, operations, and regulatory stakeholders.

| Dimension | Example target | Design implication |
|---|---:|---|
| Availability | 99.95% monthly for payment initiation | Multi-AZ deployment, health checks, controlled failover |
| Read latency | p95 under 300 ms for balance reads | Indexed read path, cache only where safe |
| Write latency | p95 under 700 ms for payment acceptance | Keep critical synchronous path short |
| Throughput | 1,000 payment requests/sec peak | Load testing, partitioning strategy, horizontal scale |
| Durability | Accepted payment instructions must not be lost | Transactional persistence, backups, durable event publication |
| Recovery | RTO 30 minutes, RPO 5 minutes | Tested DR procedures and replication strategy |
| Security | Strong customer authentication and service identity | OAuth2/OIDC, authorization, mTLS where required, secrets management |
| Auditability | Traceable state changes | Immutable audit records and correlation identifiers |

### Scope boundaries

A useful first design separates:
- Channel/API edge
- Identity and access management
- Account query capability
- Payment orchestration
- Ledger / authoritative balance capability
- Risk and limits
- Payment rail / external network adapter
- Notification
- Audit, monitoring, and operational tooling

The ledger is the financial system of record. A cache or read model must not silently become the authority for posting money movements.

## 3. Capacity-estimation method

Write assumptions before calculating.

Example assumptions:
- 10 million registered customers
- 20% daily active customers = 2 million
- 10 business actions per active customer per day
- 10 actions × 2 million = 20 million requests/day
- Average rate = 20,000,000 / 86,400 ≈ 231 requests/sec
- Peak factor of 5 → approximately 1,155 requests/sec peak

For storage:
- 20 million payment records/day
- Average persisted record size including indexes and metadata: estimate 2 KB
- Raw daily growth ≈ 40 GB/day
- 1 year raw growth ≈ 14.6 TB before replicas, backups, indexes, and retention overhead

These are rough sizing estimates. Real sizing requires measured payloads, query patterns, indexes, replication, retention, compression, and growth assumptions.

## 4. Architecture choices and trade-offs

| Decision | Option A | Option B | Questions to ask |
|---|---|---|---|
| Application style | Modular monolith | Microservices | Team boundaries, independent scaling, deployment needs, operational maturity |
| API interaction | Synchronous REST | Asynchronous messaging | Does the caller need an immediate result? What is the consistency requirement? |
| Data store | Relational database | NoSQL database | Transactions, query patterns, relationships, scale, consistency |
| Read scaling | Read replicas | Materialized read model/cache | Staleness tolerance and operational complexity |
| Deployment | Single region | Multi-region | RTO/RPO, data residency, cost, write ownership |
| Integration | Point-to-point | Event-driven | Coupling, delivery guarantees, replay, ordering |

There is no universally correct choice. State the workload, constraints, benefits, and costs behind each decision.

## 5. Core design principles

- Establish clear ownership for every business capability and data entity.
- Keep the financial ledger authoritative and append-only where the domain requires it.
- Make payment commands idempotent; retries must not create duplicate financial effects.
- Use explicit state machines for long-running business processes.
- Treat timeouts as unknown outcomes, not proof that a remote operation failed.
- Use bounded retries, exponential backoff, jitter, and dead-letter handling where appropriate.
- Propagate correlation and trace identifiers across service boundaries.
- Apply least privilege to users, services, data, and infrastructure.
- Design graceful degradation for non-critical dependencies.
- Test recovery procedures; a documented DR plan alone is insufficient.

## 6. What a good HLD should show

1. Users and external systems.
2. Edge controls: DNS, WAF, load balancer, API gateway.
3. Authentication and authorization boundaries.
4. Business services and ownership boundaries.
5. Databases, caches, event broker, and object storage.
6. Synchronous request flow and asynchronous event flow.
7. Trust boundaries and sensitive-data movement.
8. Deployment zones, availability zones, and DR region.
9. Observability and operational support components.

## 7. Interview communication template

For a 45–60 minute system-design interview:

- 5 minutes: clarify requirements and scope.
- 5 minutes: define NFRs and assumptions.
- 5 minutes: estimate traffic and data.
- 10 minutes: present HLD and critical APIs/data.
- 10–15 minutes: deep-dive the most important flow.
- 5–10 minutes: failures, security, scaling, consistency, and trade-offs.
- Final 2 minutes: summarize decisions, risks, and next validation steps.

A senior-level answer should explain *why* a design is appropriate, what can fail, how the system recovers, and how the design will be operated.

## Suggested hands-on deliverables

- `requirements.md` — functional requirements, NFRs, assumptions, and exclusions.
- `capacity-estimation.md` — calculations with assumptions and peak factors.
- `hld.md` — architecture diagram and component responsibilities.
- `trade-offs.md` — alternatives, rationale, risks, and open decisions.
- `failure-scenarios.md` — timeout, duplicate request, broker outage, database failover, region loss.

## Next module

`02-requirements-and-nfr-analysis` — requirements discovery, measurable NFRs, workload profiles, SLOs, RTO/RPO, and prioritization for banking systems.
