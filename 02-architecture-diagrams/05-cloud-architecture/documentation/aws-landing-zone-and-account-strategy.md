# AWS Landing Zone and Account Strategy

## Objectives
Create governed, isolated AWS environments with consistent identity, networking, logging, security controls, cost allocation and deployment paths.

## Example account structure
- Management / Organizations: billing and organization policies.
- Security tooling: centralized security services and delegated administration.
- Log archive: immutable or tightly controlled audit and platform logs.
- Network: shared connectivity, inspection and DNS integration.
- Shared services: approved common capabilities.
- Workload accounts: separated by environment, application or business domain.

Account boundaries should follow enterprise risk, blast-radius, ownership and regulatory requirements—not simply team preference.

## Guardrails
- AWS Organizations SCPs and account vending controls.
- Centralized CloudTrail and security findings.
- IAM Identity Center / federation and role-based access.
- KMS key policies and encryption standards.
- VPC flow logs, DNS logging and approved egress.
- Mandatory tags, budgets, quotas and cost ownership.
- Private connectivity and approved ingress patterns.

## Architecture decisions
Document who owns the landing zone, network changes, DNS, keys, firewall policies, shared services, incident response and account lifecycle.
