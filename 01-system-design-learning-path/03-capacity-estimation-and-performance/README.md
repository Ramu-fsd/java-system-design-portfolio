# 03 — Capacity Estimation and Performance Engineering

This module develops a practical method for sizing an enterprise banking platform. It connects business workload assumptions to application, JVM, database, messaging, cache, network, and Kubernetes/OpenShift capacity.

All numeric examples are illustrative. Validate production sizing with workload measurements, service-level targets, infrastructure limits, and load tests.

## Learning objectives

- Estimate average and peak TPS from business activity.
- Distinguish throughput, concurrency, latency, and utilization.
- Estimate CPU, memory, database connections, storage, and network demand.
- Understand how JVM behavior and thread models affect capacity.
- Size Kafka partitions and consumers from throughput and processing time.
- Size Redis and database tiers using workload and data-access patterns.
- Translate workload into Kubernetes/OpenShift replicas and resource requests.
- Identify bottlenecks using measurements rather than guesswork.

## 1. Start with a workload model

Collect these inputs before selecting infrastructure:

| Input | Example | Why it matters |
|---|---:|---|
| Daily active users | 2,000,000 | Demand population |
| Actions per user/day | 10 | Total request volume |
| Requests/day | 20,000,000 | Daily workload |
| Peak multiplier | 5× | Peak capacity |
| Read/write ratio | 80:20 | Data-tier design |
| Average request payload | 4 KB | Network and memory |
| Average response payload | 8 KB | Network and serialization |
| Sustained peak duration | 30 minutes | Autoscaling and queue sizing |
| Downstream fan-out | 3 calls/request | Amplification of dependency load |

Average TPS:

\[
TPS_{avg} = \frac{RequestsPerDay}{86,400}
\]

Peak TPS estimate:

\[
TPS_{peak} = TPS_{avg} \times PeakMultiplier
\]

Example:
- 2 million daily active users.
- 10 actions per user/day.
- 20 million requests/day.
- Average TPS = 20,000,000 / 86,400 ≈ 231.
- Peak multiplier = 5.
- Estimated peak ≈ 1,155 TPS.

This is an initial estimate, not a capacity guarantee. Model traffic by endpoint and business journey; login, balance reads, payment writes, and reporting may have very different resource costs.

## 2. Throughput, latency, and concurrency

These measures are related but not interchangeable:

- **Throughput:** completed operations per unit time, e.g. requests/sec.
- **Latency:** elapsed time for an operation, often reported as p50, p95, and p99.
- **Concurrency:** operations in progress at a point in time.
- **Utilization:** fraction of a resource in use.

Little's Law:

\[
L = \lambda \times W
\]

Where:
- \(L\) = average number of requests in the system.
- \(\lambda\) = arrival/completion rate per second.
- \(W\) = average time in the system, in seconds.

Example:
- Arrival rate = 1,000 requests/sec.
- Average time in system = 0.2 sec.
- Average in-flight requests ≈ 1,000 × 0.2 = 200.

Use consistent units. Little's Law uses average values for a stable system; it does not by itself predict tail latency or behavior during overload.

## 3. Estimate application CPU

A useful first approximation is CPU-seconds consumed per request.

\[
CPU\ Cores \approx \frac{RequestsPerSecond \times CPUSecondsPerRequest}{TargetUtilization}
\]

Example:
- Peak throughput = 1,000 requests/sec.
- Measured CPU time = 0.004 CPU-seconds/request.
- Target average utilization = 65%.
- Estimated cores = (1,000 × 0.004) / 0.65 ≈ 6.2 cores.

This estimate must be measured under representative load. Include garbage collection, serialization, TLS, logging, sidecars, background work, and headroom. Avoid sizing from wall-clock latency because waiting on I/O is not equivalent to CPU consumption.

## 4. JVM and Java service capacity

Measure the running application under load:
- CPU usage and throttling.
- Heap occupancy after garbage collection.
- Allocation rate and GC pause time.
- Thread count and runnable/blocked states.
- Virtual-thread count where applicable.
- Direct/native memory.
- Connection-pool usage and wait time.
- Request queue depth and executor saturation.

### Memory model

A container's memory limit must cover more than Java heap:

- Java heap (`-Xmx`)
- Metaspace
- Code cache
- Thread stacks
- Direct buffers and native libraries
- JVM runtime overhead
- Agents and observability instrumentation

Do not set `-Xmx` equal to the container memory limit. Leave tested headroom for non-heap and native memory. Confirm behavior with container-aware JVM settings and production-like tests.

### Threading and I/O

- Platform threads consume native stack memory and are a finite resource.
- Virtual threads can make blocking I/O workloads easier to scale, but do not increase CPU capacity or remove database connection limits.
- Bound access to scarce resources such as database connections and downstream APIs.
- Avoid unbounded queues; they convert overload into memory pressure and latency.

## 5. Database connection-pool sizing

A connection pool is a concurrency control mechanism, not a direct multiplier of TPS.

Consider:
- Database maximum connections.
- Connections reserved for administration, batch, and other applications.
- Number of service instances.
- Pool maximum per instance.
- Average and tail query duration.
- Database CPU, I/O, locks, and transaction duration.

Example:
- Database connection budget for this application = 120.
- Maximum application replicas = 6.
- Initial per-instance pool ceiling = 120 / 6 = 20.

This is only a budget split. Validate actual concurrency and database saturation. If replicas scale to 12 without reducing per-pod pool size, the aggregate possible connections become 240 and can overload the database.

Track:
- Active, idle, and pending connections.
- Connection acquisition latency/timeouts.
- Query duration and slow queries.
- Lock waits, deadlocks, CPU, IOPS, and replication lag.

## 6. Kafka throughput and partition planning

Kafka partition count should be derived from throughput, consumer parallelism, ordering requirements, and broker capacity—not chosen from a generic rule.

A rough starting calculation:

\[
Partitions \approx \left\lceil \frac{TargetConsumerThroughput}{MeasuredThroughputPerPartition} \right\rceil
\]

Example:
- Target consumer processing rate = 12,000 events/sec.
- Benchmark shows one consumer task can process 1,500 events/sec for the real event size and processing logic.
- Initial partition estimate = ceil(12,000 / 1,500) = 8.

Then validate:
- Producer throughput and broker disk/network capacity.
- Replication factor and ISR behavior.
- Key distribution and hot partitions.
- Ordering requirements per account/payment key.
- Consumer processing time and external dependency limits.
- Rebalance time and recovery after consumer failure.
- Retention, segment storage, and replication overhead.

More partitions are not automatically better. They increase metadata, file handles, recovery work, and operational overhead. A single hot key can remain a bottleneck even with many partitions.

## 7. Redis capacity considerations

Estimate:
- Number of keys.
- Average serialized value size.
- Key and object overhead.
- TTL distribution and expiration rate.
- Peak operations/sec.
- Memory headroom and fragmentation.
- Replication and failover overhead.

A first-order memory estimate:

\[
Memory \approx KeyCount \times (AverageValueBytes + EstimatedOverhead)
\]

Example:
- 2 million cached entries.
- Average value = 1 KB.
- Estimated total per-entry memory including key and overhead = 1.5 KB.
- Approximate data memory = 3 GB before operational headroom and replication.

Use real Redis memory measurements; object and allocator overhead varies significantly by data type and encoding.

For financial data, define cache staleness tolerance explicitly. Redis should not become the authoritative ledger merely because it is faster.

## 8. Storage and network estimates

### Storage

\[
DailyStorage = RecordsPerDay \times AveragePersistedRecordSize
\]

Include:
- Indexes and database page overhead.
- Replicas and standby copies.
- Backups and point-in-time recovery logs.
- Kafka retention and replication.
- Audit and compliance retention.
- Growth and archival policies.

### Network

\[
Bandwidth \approx RequestsPerSecond \times AverageBytesPerRequest
\]

Calculate inbound and outbound separately. Include TLS overhead, retries, replication, Kafka traffic, service-to-service calls, and cross-zone/cross-region transfer.

Example:
- 1,000 requests/sec × 4 KB request ≈ 4 MB/sec inbound, before protocol overhead.
- 1,000 responses/sec × 8 KB response ≈ 8 MB/sec outbound, before protocol overhead.

## 9. Kubernetes / OpenShift capacity

A simple replica estimate can begin with measured sustainable per-pod throughput:

\[
Replicas = \left\lceil \frac{PeakTPS}{SustainableTPSPerPod} \right\rceil
\]

Example:
- Peak target = 1,200 TPS.
- Load test shows one pod sustainably handles 200 TPS within latency and resource targets.
- Base replicas = ceil(1,200 / 200) = 6.
- Add required failure/headroom capacity according to the availability design.

Validate:
- CPU and memory requests/limits.
- HPA metrics and scale-up behavior.
- Startup/readiness time and warm-up.
- Pod disruption budgets and anti-affinity/topology spread.
- Node capacity and cluster autoscaler behavior.
- Database and downstream connection budgets.
- Rolling deployment surge/unavailable settings.
- Resource quotas and namespace limits.

Autoscaling cannot instantly handle every spike. Maintain sufficient baseline capacity for the scale-up delay and critical workloads.

## 10. Find the bottleneck: practical diagnostic order

When latency rises under load, inspect the full request path:

1. API gateway / ingress: request rate, throttling, TLS, queueing.
2. Application: CPU, heap, GC, threads, executor queues.
3. Database: pool waits, slow SQL, locks, CPU, I/O.
4. Kafka: producer errors, broker load, partition skew, consumer lag.
5. Redis: latency, CPU, memory, evictions, hot keys.
6. Downstream services: latency, timeouts, retries, rate limits.
7. Platform: CPU throttling, node pressure, network, DNS, storage.

Correlate traces, metrics, and logs with the same request or business correlation identifier. Avoid tuning a component before identifying the constrained resource.

## 11. Performance test plan

| Test | Purpose | Evidence |
|---|---|---|
| Baseline | Establish normal behavior | p50/p95/p99, CPU, memory |
| Load | Validate expected peak | Throughput, latency, error rate |
| Stress | Find saturation point | Breaking point and failure mode |
| Spike | Test abrupt demand increase | Scale response and queue behavior |
| Soak | Find long-running issues | Memory drift, GC, connection leaks |
| Failover | Test degraded operation | Recovery time, data correctness |
| Capacity | Determine sustainable limit | Maximum throughput within SLO |

Always record test environment, software version, data volume, workload profile, warm-up period, duration, and success criteria.

## 12. Architect-level interview questions

1. How do you derive peak TPS from business usage?
2. Explain Little's Law and where it is useful.
3. How do throughput, latency, and concurrency differ?
4. How do you estimate CPU cores from measured request cost?
5. Why should a database pool not be scaled linearly with application replicas?
6. How do virtual threads affect database connection capacity?
7. How do you determine Kafka partition count?
8. Why can adding partitions fail to solve a hot-key problem?
9. How do you estimate Redis memory requirements?
10. How do you size an OpenShift deployment for peak traffic and pod failure?
11. Why can HPA fail to protect an application from a sudden traffic spike?
12. How do you identify the actual bottleneck in a multi-service request path?

## Suggested hands-on deliverables

- `workload-assumptions.md`
- `capacity-calculations.md`
- `jvm-and-container-sizing.md`
- `database-and-kafka-sizing.md`
- `redis-and-network-sizing.md`
- `openshift-replica-and-hpa-sizing.md`
- `performance-test-plan.md`

## Next module

`04-api-design-and-contracts` — REST API design, versioning, pagination, idempotency, error contracts, OpenAPI, and banking payment API examples.
