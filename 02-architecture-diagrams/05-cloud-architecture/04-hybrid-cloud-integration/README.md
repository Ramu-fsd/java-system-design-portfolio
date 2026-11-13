# Hybrid Cloud Enterprise Integration

**Domain:** Hybrid enterprise

## Business context
Connect on-premises applications and shared enterprise services to private AWS workloads while preserving DNS, identity, network inspection and operational governance.

## Main components
- **Data Center / Apps** — edge / platform / workload component.
- **Infoblox / Enterprise DNS** — edge / platform / workload component.
- **Direct Connect / VPN** — edge / platform / workload component.
- **Transit Gateway / Network Hub** — edge / platform / workload component.
- **Firewall / Inspection** — edge / platform / workload component.
- **Private API / Internal ALB** — edge / platform / workload component.
- **AWS / ROSA Workloads** — edge / platform / workload component.
- **Federation / Vault / PKI** — edge / platform / workload component.
- **Central Logs / SIEM** — edge / platform / workload component.

## Architecture focus
Document route propagation, overlapping CIDRs, DNS forwarding, certificate trust, firewall ownership, asymmetric routing, failover paths and end-to-end support boundaries.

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
