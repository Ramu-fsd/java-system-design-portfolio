# Cloud Architecture Portfolio

Five cloud architecture case studies focused on AWS and enterprise workloads, with special attention to Java/Spring Boot services, OpenShift on AWS (ROSA), security, networking, resilience, automation and operations.

## Case studies
1. [AWS Three-Tier Application](01-aws-three-tier-application/README.md) — Route 53, WAF, ALB, application tier, RDS and S3.
2. [Cloud-Native Microservices on ROSA](02-cloud-native-rosa-platform/README.md) — OpenShift on AWS, ingress, service workloads, Kafka, data and platform operations.
3. [AWS Serverless Event Platform](03-aws-serverless-event-platform/README.md) — API Gateway, Lambda, EventBridge, SQS, DynamoDB and S3.
4. [Hybrid Cloud Enterprise Integration](04-hybrid-cloud-integration/README.md) — on-premises connectivity, DNS, identity, private APIs and shared services.
5. [Multi-Region High Availability](05-multi-region-ha-dr/README.md) — regional traffic management, data replication, failover, backup and recovery.

## Shared documentation
- AWS landing zone and account strategy
- Network, DNS and ingress patterns
- Security and identity reference
- Infrastructure as Code and CI/CD
- Observability, NFR and DR planning
- Cloud architecture review checklist
- Solution Architect interview guide

## Technology alignment
Examples include AWS Route 53, WAF, CloudFront, S3, ALB, API Gateway, EC2, Auto Scaling, RDS, DynamoDB, Lambda, SQS, SNS, EventBridge, IAM, KMS, CloudWatch, OpenShift on AWS (ROSA), Kubernetes, Terraform, Jenkins, Vault, internal PKI and Splunk.

**Important:** These are reference designs, not deployable Terraform modules, production manifests, or a claim that every service belongs in every workload. Validate service availability, regional support, enterprise guardrails, cost, security and operational ownership before implementation.
