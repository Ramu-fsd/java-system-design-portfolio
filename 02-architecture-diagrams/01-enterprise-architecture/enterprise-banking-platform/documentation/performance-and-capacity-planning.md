# Performance and Capacity Planning

## 1. Workload model

Use a business-first workload model. For each journey, capture:
- Daily transaction volume.
- Peak-hour share of daily volume.
- Peak-to-average factor and short burst factor.
- Read/write mix and payload size.
- Synchronous calls and emitted Kafka events per transaction.
- Data growth, retention and reporting workload.
- Regional distribution and batch-window overlap.

### Example only

Assume 2,000,000 fund-transfer submissions per day. If 15% occur in the busiest hour:

`Peak-hour rate = (2,000,000 × 0.15) / 3,600 ≈ 83.3 requests/second`

If a 2.5x short burst is agreed:

`Burst rate ≈ 208 requests/second`

This is a workload illustration, not a production forecast. Real models should distinguish accepted transfers, validation calls, ledger postings, status polling and downstream events.

## 2. Pod capacity estimate

Suppose a representative load test shows one payment-service pod can sustain 40 requests/second while meeting its latency and error objectives.

`Base pods = ceil(208 / 40) = 6`

With 30% headroom:

`Planning pods = ceil(6 × 1.30) = 8`

This estimate is valid only if the database, Kafka, network, CPU throttling and downstream services can sustain the corresponding load. Validate across AZ placement and node failure.

## 3. Database connection budget

For example, if a service has 8 pods and each pod has a maximum pool size of 20:

`Maximum possible connections = 8 × 20 = 160`

Add all services, background workers, admin sessions, migration jobs and monitoring connections before comparing with the database budget. A per-pod pool that looks small can become unsafe after HPA scale-out.

Tune pool size from measured connection hold time and DB concurrency. Increasing pool size can reduce application-side waiting while making database contention worse.

## 4. Kafka sizing considerations

Partition count is influenced by:
- Required consumer parallelism.
- Throughput per partition and broker.
- Ordering key and hot-key distribution.
- Retention and storage growth.
- Replication factor and availability requirements.
- Rebalance and recovery time.

Do not derive partition count from throughput alone. Benchmark representative message sizes and key distributions. A single hot customer/account key can bottleneck one partition even when other partitions are idle.

## 5. Java 21 performance considerations

- Profile allocation rate and object churn before changing GC settings.
- Observe heap occupancy, pause time, CPU, safepoints and container memory.
- Ensure JVM memory sizing leaves room for metaspace, direct buffers, thread stacks and native memory within the container limit.
- Virtual threads improve scalability for many blocking tasks but do not remove limits imposed by DB pools, HTTP connection pools or remote services.
- Avoid pinning-sensitive synchronized/blocking patterns in virtual-thread-heavy paths; profile the actual JDK and framework versions.
- Benchmark cold start and warm steady state separately.

## 6. HPA design checklist

- Set realistic CPU/memory requests.
- Define minimum and maximum replicas.
- Select metrics aligned to bottlenecks.
- Set scale-up/down behavior and stabilization.
- Ensure node capacity and quotas permit scheduling.
- Protect databases and downstream APIs with service-level concurrency caps.
- Test scale-out delay, pending pods, node provisioning and scale-in during active requests.
- Use PodDisruptionBudgets and topology spread where appropriate.

## 7. Load test acceptance report

Capture:
- Test environment and version.
- Data volume and data distribution.
- Request mix and arrival model.
- Warm-up, measurement and cool-down periods.
- Offered load versus achieved throughput.
- p50, p95 and p99 latency.
- Error and timeout rates.
- CPU, memory, GC, pool wait, DB and Kafka metrics.
- Autoscaling events and pod scheduling delay.
- Bottleneck, remediation and retest evidence.

A test passes only when business journey SLOs and correctness checks pass together. High throughput with duplicate postings, lost events or unbounded lag is not a successful banking performance result.
