# AWS Serverless Event Platform

**Domain:** Event-driven business processing

## Business context
Accept bursty API requests and asynchronously process workflows with managed compute, queues, event routing and scalable data stores.

## Main components
- **API Client** — edge / platform / workload component.
- **API Gateway / WAF** — edge / platform / workload component.
- **AWS Lambda** — edge / platform / workload component.
- **EventBridge** — edge / platform / workload component.
- **SQS / DLQ** — edge / platform / workload component.
- **Worker Lambda** — edge / platform / workload component.
- **DynamoDB** — data / storage component.
- **S3 Archive** — data / storage component.
- **CloudWatch / Alarms** — edge / platform / workload component.

## Architecture focus
Use SQS for buffering and retry isolation, DLQs for poison messages, and idempotent Lambda handlers. Model concurrency, throttles, cold-start impact, payload limits, retry behavior and downstream capacity.

## Diagrams
- `diagrams/high-level-architecture.drawio`
- `diagrams/component-and-network-view.drawio`
- `mermaid/high-level-architecture.mmd`
- `mermaid/request-or-failure-flow.mmd`

## Documentation
- Architecture overview
- Network and connectivity
- Security and identity
- NFR, resilience and operations
- Architecture Decision Records

Reference design only. Confirm regional availability, product constraints, enterprise standards and actual workload requirements before implementation.
