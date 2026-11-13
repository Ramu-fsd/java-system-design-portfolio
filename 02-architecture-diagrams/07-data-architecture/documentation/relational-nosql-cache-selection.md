# Relational, NoSQL and Cache Selection Guide

| Technology | Good fit | Important design checks |
|---|---|---|
| Oracle / PostgreSQL | Relational transactions, constraints, joins, SQL | Isolation, indexing, connection pools, HA, partitioning |
| DynamoDB | Known key-based access patterns, elastic managed scale | Partition-key distribution, hot keys, GSIs, conditional writes, TTL |
| Redis | Low-latency cache, ephemeral coordination, rate limits | Eviction, TTL, invalidation, persistence, failover |
| Snowflake | Analytical SQL and governed data workloads | Warehouse sizing, freshness, access policy, cost and workload isolation |
| Object storage (S3) | Durable files, raw/curated data zones, archives | Lifecycle, encryption, object layout, catalog and access policies |

Choose based on access patterns, consistency, transaction boundaries, scale, latency, cost, team expertise and recovery. Redis should not silently become the authoritative financial ledger.
