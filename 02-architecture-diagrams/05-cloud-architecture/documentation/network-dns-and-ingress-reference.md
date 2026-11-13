# Network, DNS and Ingress Reference

## Typical internet-facing path
Client → Route 53 (public DNS) → CloudFront and/or AWS WAF → ALB or API Gateway → application target.

The exact path depends on whether the endpoint serves static content, HTTP APIs, private APIs or a container ingress.

## Private workload path
Private client / corporate network → VPN or Direct Connect → Transit Gateway / approved hub → VPC route and inspection controls → internal ALB / private API → workload.

## DNS ownership
Route 53 may host AWS zones, while enterprise DNS such as Infoblox may remain authoritative for corporate zones. Define delegation, conditional forwarding, split-horizon behavior, record ownership, TTL and failover procedures.

## Important distinctions
- CloudFront is a CDN and edge distribution service; it can cache static assets and selected API responses.
- S3 can host static assets; it is not a general-purpose application server.
- ALB distributes HTTP/HTTPS traffic to registered targets; it does not replace API authorization.
- API Gateway provides API-specific features such as throttling, stages and authorizers; it is not automatically required in front of every ALB.
- WAF filters requests at supported edge or regional entry points; it does not replace application security.
- Public browser clients normally use HTTPS and user authentication. Enterprise client-certificate mTLS is generally for managed clients or service-to-service traffic, not ordinary browsers.

## Network review
Check CIDR planning, subnet tiers, route tables, NAT/egress, security groups, NACLs, endpoints, DNS resolution, MTU, inspection, flow logs and cross-AZ data transfer.
