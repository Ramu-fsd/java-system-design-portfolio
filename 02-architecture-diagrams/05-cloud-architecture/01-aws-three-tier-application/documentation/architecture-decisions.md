# AWS Three-Tier Application — Architecture Decision Records

## ADR-001: Prefer managed cloud capabilities where operationally justified
**Status:** Proposed

**Decision:** Use managed services when they satisfy workload, security, portability, cost and operational requirements.

**Trade-offs:** Reduced undifferentiated operations versus provider coupling, service limits and pricing dependencies.

## ADR-002: Separate public ingress from private workload paths
**Status:** Proposed

**Decision:** Expose only approved entry points and keep application/data tiers private where possible.

**Trade-offs:** More network and DNS design, but a smaller attack surface.

## ADR-003: Automate infrastructure and application delivery
**Status:** Proposed

**Decision:** Use reviewed IaC and controlled CI/CD promotion with policy and security checks.

**Trade-offs:** Pipeline and state management become critical production systems.

## ADR-004: Design recovery around business RTO/RPO
**Status:** Proposed

**Decision:** Select AZ and regional recovery patterns per workload and data consistency needs.

**Trade-offs:** Higher cost and complexity for stronger recovery objectives.

## Context-specific decision
Use CloudFront and S3 for static assets, while API traffic follows an authenticated path to application services. ALB and API Gateway are not interchangeable; include API Gateway only when API-specific governance/features justify it.
