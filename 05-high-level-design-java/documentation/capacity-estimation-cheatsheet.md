# Capacity Estimation Cheatsheet

- Requests/day = active users × requests/user/day.
- Average RPS = requests/day ÷ 86,400.
- Peak RPS = average RPS × measured peak factor.
- Concurrent requests ≈ arrival rate × average service time (Little's Law).
- Storage growth = records/day × average record size × retention × index/replication overhead.
- Kafka throughput depends on message size, partitioning, replication factor, compression and consumer work.
- Database connection pool size must be bounded by database capacity, not simply replica count.

Use measured workload distributions and safety headroom. Never treat a back-of-the-envelope estimate as a load-test result.
