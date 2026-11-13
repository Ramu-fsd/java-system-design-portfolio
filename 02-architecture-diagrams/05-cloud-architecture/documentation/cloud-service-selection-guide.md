# Cloud Service Selection Guide

| Requirement | Candidate service / pattern | Design question |
|---|---|---|
| Static web assets | S3 + CloudFront | Cache policy, invalidation, origin access and SPA routing? |
| HTTP load balancing | ALB | Are L7 routing and target health sufficient? |
| API governance | API Gateway | Are quotas, API keys, authorizers, stages or usage plans needed? |
| Container platform | ROSA / OpenShift | Who owns cluster, operators, ingress, upgrades and node capacity? |
| Relational transactions | RDS / Aurora | Engine compatibility, HA, connection limits, backup and failover? |
| Key-value access | DynamoDB | Access patterns, partition keys, hot partitions and consistency? |
| Event routing | EventBridge | Event filtering and fan-out or ordered durable stream? |
| Durable queue | SQS | Visibility timeout, DLQ, FIFO ordering and idempotency? |
| Streaming log | Kafka / Confluent | Partition ordering, replay, throughput and consumer ownership? |
| Object archive | S3 | Lifecycle, versioning, immutability and restore objectives? |

Choose based on requirements and operational ownership, not because a service is fashionable.
