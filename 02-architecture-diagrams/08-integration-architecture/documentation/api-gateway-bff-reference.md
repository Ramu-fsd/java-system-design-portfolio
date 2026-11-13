# API Gateway and BFF Reference

## Gateway responsibilities
TLS termination or pass-through by design, WAF integration, authentication/token checks, routing, quotas, throttling, request size limits, API analytics and controlled version routing.

## Domain service responsibilities
Business authorization, object ownership, invariants, transaction boundaries, idempotency and authoritative data access remain with domain services.

## BFF guidance
A BFF is useful when web/mobile clients need different aggregation, payload shapes or release cadence. Avoid duplicating business rules across BFFs. Keep the BFF thin and define ownership and SLOs.

## AWS / ROSA context
CloudFront can distribute static frontend assets; ALB provides Layer 7 load balancing to configured targets; API Gateway provides API-specific governance and routing capabilities. They are not interchangeable. Java services may run on ROSA/OpenShift on AWS; do not assume EKS. Use the organization's DNS authority (for example, Infoblox with defined delegation/forwarding) and document the complete ingress path.
