# 06 — Caching and Data Access Patterns

This module covers caching strategies for distributed applications, with Redis and enterprise banking examples. The focus is not simply reducing database calls: a production cache must have a defined consistency model, failure behavior, security boundary, capacity plan, and invalidation strategy.

## Learning objectives

- Choose between cache-aside, read-through, write-through, and write-behind patterns.
- Design TTL and invalidation policies.
- Prevent cache stampedes, penetration, and hot-key overload.
- Understand Redis data structures and operational considerations.
- Decide when stale data is acceptable.
- Protect sensitive banking data in cache.
- Measure cache effectiveness and diagnose failures.

## 1. Why cache?

Caching can reduce:
- Repeated database reads.
- Response latency for frequently accessed data.
- Load on expensive downstream services.
- Repeated computation.

Caching also introduces:
- Stale data and invalidation complexity.
- Additional network hops and failure modes.
- Memory and eviction pressure.
- Operational and consistency overhead.

Cache only when the access pattern and freshness requirements justify it.

## 2. Cache-aside (lazy loading)

Flow:
1. Application receives a read request.
2. It checks Redis using a stable cache key.
3. On hit, it returns the cached value.
4. On miss, it reads the source database.
5. It populates Redis with a TTL.
6. It returns the value.

Example:

```java
public AccountView getAccount(String accountId) {
    String key = "account:" + accountId;

    AccountView cached = redisTemplate.opsForValue().get(key);
    if (cached != null) {
        return cached;
    }

    AccountView account = accountRepository.findViewById(accountId)
        .orElseThrow(AccountNotFoundException::new);

    redisTemplate.opsForValue().set(key, account, Duration.ofMinutes(5));
    return account;
}
```

This is illustrative code; serialization, null handling, tenant scoping, authorization, and error behavior must be designed for the application.

Advantages:
- Simple to adopt.
- Cache is populated only for accessed data.
- Cache outage can often fall back to the database, subject to capacity controls.

Risks:
- First request after expiry is slower.
- Concurrent misses can overwhelm the database.
- Data can remain stale until expiry or explicit invalidation.

## 3. Write strategies

### Write-through

The application updates the cache and source store as part of the write flow. The exact ordering and failure semantics must be specified; Redis and a relational database do not share a normal atomic transaction.

### Write-behind / write-back

The application writes to the cache first and persists to the source later. This can reduce write latency but risks data loss and complex recovery if the cache is not a durable, authoritative write log. It is generally inappropriate as the sole persistence mechanism for critical financial postings.

### Cache invalidation after database commit

A common pattern is:
1. Commit the database transaction.
2. Invalidate affected cache keys.
3. On the next read, reload from the source.

There is a failure window if the database commits but invalidation fails. Use retryable invalidation, an outbox/event-driven invalidation mechanism, or a bounded TTL as appropriate. Define how stale reads are handled in that window.

## 4. Cache consistency and freshness

For each cached data type, define:
- Source of truth.
- Maximum acceptable staleness.
- TTL and refresh policy.
- Invalidation triggers.
- Behavior if invalidation fails.
- Read-after-write requirements.
- Behavior during Redis outage or replication lag.

Example policy table:

| Data | Possible cache policy | Important caution |
|---|---|---|
| Product catalogue | Longer TTL | Usually tolerates some staleness |
| Reference data | TTL plus event invalidation | Version and freshness matter |
| Customer profile summary | Short TTL plus invalidation | Enforce tenant/customer authorization |
| Payment status | Very short TTL or direct authoritative read | Stale state can mislead customers |
| Available account balance | Avoid casual caching; use a defined authoritative/consistency design | Financial correctness takes priority |

A cache hit is not proof that the value is current.

## 5. TTL strategies

- Fixed TTL: simple expiry after a defined duration.
- TTL with jitter: randomize expiry to reduce synchronized expiration.
- Sliding expiration: refresh TTL on access; can keep hot data indefinitely.
- Explicit invalidation: remove or version keys after a business update.
- Refresh-ahead: refresh before expiry when access patterns justify it.

Avoid one universal TTL for every entity. Tie TTL to business freshness requirements and observed access patterns.

## 6. Prevent cache stampedes and hot-key overload

### Cache stampede

Many requests miss or expire the same key simultaneously and all query the database.

Mitigations:
- Per-key request coalescing / single-flight loading.
- TTL jitter.
- Refresh-ahead for known hot keys.
- Short-lived distributed locks only when their correctness and failure semantics are understood.
- Rate limiting and bounded fallback to the database.

### Cache penetration

Requests repeatedly ask for keys that do not exist.

Mitigations:
- Validate identifiers.
- Use short-lived negative caching where safe.
- Apply request throttling.
- Avoid caching arbitrary untrusted key spaces indefinitely.

### Hot keys

One key receives a disproportionate share of traffic.

Mitigations:
- Replicate or locally cache suitable immutable values.
- Split or redesign access patterns when business semantics permit.
- Use request coalescing.
- Monitor per-key or key-pattern concentration.
- Avoid putting a highly contended global counter on every critical request.

## 7. Redis data structures

| Structure | Useful patterns | Example |
|---|---|---|
| String | Simple value, serialized object, counter | Account summary cache |
| Hash | Field-oriented object | Profile attributes |
| Set | Unique membership | User role or feature membership |
| Sorted set | Ordered score/rank | Recent activity ranking |
| List | Queue-like access pattern | Carefully bounded work list |
| Stream | Append-oriented event log | Lightweight event processing use cases |

Choose a structure based on operations, atomicity needs, memory cost, and access patterns. Redis data structures do not automatically replace Kafka or a durable system of record.

## 8. Cache key design and multi-tenancy

Good keys should be:
- Deterministic and versioned where schema changes are possible.
- Scoped by tenant or security boundary where applicable.
- Consistent across services.
- Free of secrets and unnecessary personal data.
- Designed to avoid collisions and uncontrolled cardinality.

Example:

```text
v2:tenant:{tenantId}:account-summary:{accountId}
```

Never rely on a cache key alone for authorization. Authenticate and authorize each request before returning data.

## 9. Redis availability and failure behavior

Plan for:
- Connection timeouts and bounded retries.
- Circuit breaking or controlled bypass.
- Database protection when Redis is unavailable.
- Memory limits, eviction policy, and fragmentation.
- Replication and failover behavior.
- Persistence settings if the workload needs them.
- TLS, authentication, network isolation, and secret rotation.
- Monitoring for latency, hit ratio, evictions, memory, CPU, and rejected connections.

A cache outage can move the full read load to the database. Capacity-plan and test that fallback path; otherwise the cache outage can become a database outage.

## 10. Cache metrics

Track:
- Hit ratio and miss ratio.
- GET/SET latency percentiles.
- Operations per second.
- Evictions and expired keys.
- Memory utilization and fragmentation.
- Connection count and rejected connections.
- Hot-key concentration.
- Database load during cache misses and outages.
- Stale-read incidents and invalidation lag where measurable.

A high hit ratio is not automatically good if the cache serves stale or unauthorized data.

## 11. Banking example: account summary

A customer opens an account summary page:
1. API authenticates the caller and checks account access.
2. Service reads an account-summary cache key.
3. On a miss, it reads an approved query model or database.
4. It returns a response with clearly defined balance semantics and an as-of timestamp if appropriate.
5. A committed account/profile change triggers invalidation or version change.
6. Critical balance/payment commands still validate against the authoritative ledger/balance mechanism.

Do not use a cache to make a financial authorization decision unless the domain has explicitly designed and approved that consistency model.

## 12. Architect-level interview questions

1. Explain cache-aside and its failure modes.
2. Compare cache-aside, write-through, and write-behind.
3. Why is cache invalidation difficult in distributed systems?
4. How do you prevent a cache stampede?
5. What is a hot key and how would you mitigate it?
6. How do you protect a database when Redis is unavailable?
7. How would you cache payment status or account summaries safely?
8. What is the difference between TTL and explicit invalidation?
9. Which Redis data structure would you choose for different access patterns?
10. How do you monitor cache effectiveness beyond hit ratio?

## Suggested hands-on deliverables

- `redis-cache-aside-example.md`
- `cache-invalidation-design.md`
- `cache-stampede-mitigation.md`
- `banking-cache-freshness-matrix.md`
- `redis-capacity-and-operations.md`

## Next module

`07-messaging-and-event-driven-system-design` — broker selection, event contracts, delivery semantics, ordering, retries, dead-letter queues, and event-driven banking workflows.
