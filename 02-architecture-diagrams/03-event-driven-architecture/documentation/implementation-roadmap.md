# Implementation Roadmap: Java 21, Spring Boot and Kafka

## Phase 1 — Domain and contract
- Identify business aggregates, commands, facts, ownership, and consumers.
- Define event envelope, schema format (Avro/Protobuf/JSON Schema), compatibility policy, and topic catalogue.
- Define partition keys, retention, classification, and throughput assumptions.

## Phase 2 — Producer reliability
- Implement local DB transaction plus outbox record.
- Publish through a relay or CDC connector.
- Configure producer idempotence, acknowledgements, retries, compression, and timeouts based on platform standards.
- Add schema validation and contract tests.

## Phase 3 — Consumer reliability
- Implement idempotency/inbox table or durable deduplication.
- Configure concurrency with partition count and DB pool capacity in mind.
- Add bounded retry, DLQ, replay, and reconciliation.
- Ensure offset commit follows successful durable processing.

## Phase 4 — Platform and security
- Provision topics, ACLs, quotas, replication, and Schema Registry.
- Integrate workload identity, TLS, secret rotation, and audit.
- Deploy services to OpenShift on AWS (ROSA) through CI/CD.

## Phase 5 — Production readiness
- Load test peak and burst rates; test hot keys and slow consumers.
- Validate failure handling, broker/AZ disruption, replay, and DR.
- Define SLI/SLO, alerts, dashboards, runbooks, and ownership.
- Review data privacy, retention, and regulatory obligations.

## Spring Kafka implementation topics
- `KafkaTemplate`, `@KafkaListener`, listener container acknowledgement modes.
- Error handlers, retry topics vs blocking retries, DLQ publishing.
- Record interceptors, headers, tracing, and observation.
- Avro serializers/deserializers and Schema Registry.
- Transactional producer scope and its limits across external systems.
- Testing with embedded/test containers and contract compatibility checks.
