# Capacity and Performance Review Checklist

## Workload
- [ ] Average and peak TPS are calculated from explicit assumptions.
- [ ] Traffic is modelled by endpoint and business journey.
- [ ] Peak multiplier and burst duration are documented.
- [ ] Read/write mix, payload sizes, and fan-out are understood.
- [ ] Retry amplification and recovery traffic are considered.

## Application and JVM
- [ ] CPU cost/request is measured under representative load.
- [ ] Heap and non-heap memory are measured.
- [ ] GC pauses and allocation rate are reviewed.
- [ ] Thread/executor saturation is monitored.
- [ ] Virtual threads do not bypass downstream concurrency limits.
- [ ] Container memory leaves native-memory headroom.

## Data and messaging
- [ ] Aggregate database connection budget is calculated across all replicas.
- [ ] Query duration, locks, I/O, and pool waits are measured.
- [ ] Kafka partitions reflect throughput, ordering, and consumer parallelism.
- [ ] Hot keys and partition skew are checked.
- [ ] Redis memory includes key/value overhead and replication.
- [ ] Cache staleness is acceptable for the business operation.

## OpenShift / Kubernetes
- [ ] Sustainable throughput per pod is load-tested.
- [ ] Replica count includes failure and capacity headroom.
- [ ] CPU/memory requests and limits are tested.
- [ ] HPA metrics and scale-up delay are understood.
- [ ] Node capacity, topology spread, and disruption budgets are checked.
- [ ] Database/downstream capacity remains safe at maximum replica count.

## Validation
- [ ] Baseline, load, stress, spike, soak, and failover tests are planned.
- [ ] p50, p95, p99, throughput, and error rate are captured.
- [ ] Test data volume and environment resemble production.
- [ ] Bottleneck analysis uses correlated traces, metrics, and logs.
- [ ] Results and assumptions are documented for review.
