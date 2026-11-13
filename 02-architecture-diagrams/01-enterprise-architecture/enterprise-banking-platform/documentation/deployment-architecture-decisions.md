# Deployment Architecture Decisions

## ADR-DEP-001: Separate static UI delivery from API compute

**Decision:** Deliver React assets through CloudFront backed by private S3; route API calls through a separately governed API entry path.

**Reason:** Static content delivery scales independently and does not require application pods to serve bundles.

**Trade-off:** Requires cache invalidation/versioned asset strategy and careful CORS / CSP configuration.

## ADR-DEP-002: Keep application workloads private

**Decision:** Place ROSA application workloads in private subnets and expose only approved ingress endpoints.

**Reason:** Reduces direct internet exposure and supports layered network controls.

**Trade-off:** Requires explicit private connectivity, egress design, DNS and operational access paths.

## ADR-DEP-003: Use a supported API Gateway private integration

**Decision:** Use an integration pattern supported by the selected API Gateway type and target (for example, a VPC Link pattern).

**Reason:** Preserves centralized API policies while avoiding public exposure of internal services.

**Trade-off:** Exact target support and topology must be validated; avoid assuming all API Gateway products support the same integration targets.

## ADR-DEP-004: Multi-AZ is not multi-region DR

**Decision:** Design high availability within a region and define regional DR separately.

**Reason:** AZ failure and regional disaster are different failure domains.

**Trade-off:** Cross-region recovery adds cost, replication complexity, data consistency considerations and operational procedures.
