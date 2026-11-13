# Network and Connectivity Design

## Network zones
- Public edge: only approved internet-facing endpoints.
- Ingress / DMZ: WAF, CDN, API entry and load balancing as required.
- Private application subnets: compute, containers and internal services.
- Data subnets: databases, caches and private endpoints.
- Management plane: CI/CD, administration, monitoring and security tooling.

## Design checks
- VPC CIDR allocation and overlap with on-premises networks.
- Public/private subnet route tables and controlled egress.
- NAT gateways, VPC endpoints and data-transfer cost.
- Security groups, NACLs, firewall inspection and flow logs.
- Route 53 zones, Infoblox delegation, conditional forwarding and split DNS.
- Direct Connect / VPN redundancy, Transit Gateway routing and failover.
- TLS termination, certificate lifecycle and trust chains.

## Ingress decision
Choose CloudFront, WAF, ALB, API Gateway or OpenShift ingress based on protocol, routing, caching, authentication, throttling, private access and ownership requirements. Avoid unnecessary layers that add latency and operational complexity.
