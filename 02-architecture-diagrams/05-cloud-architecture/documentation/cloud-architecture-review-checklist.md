# Cloud Architecture Review Checklist

- [ ] Landing zone, account boundaries and workload ownership are clear.
- [ ] Region/AZ strategy and service availability are validated.
- [ ] VPC CIDRs, subnet tiers, routes, egress and private endpoints are reviewed.
- [ ] DNS authority, delegation, split-horizon and failover are documented.
- [ ] Ingress path is justified: CloudFront, WAF, ALB, API Gateway or OpenShift ingress.
- [ ] Human, pipeline and workload identities are separated.
- [ ] Secrets, certificates, keys and rotation have owners.
- [ ] Data classification, encryption, retention and backup are addressed.
- [ ] Terraform state, approvals, drift and policy checks are controlled.
- [ ] CI/CD artifact promotion, rollback and deployment evidence are defined.
- [ ] Autoscaling is bounded by database, broker and downstream capacity.
- [ ] SLIs/SLOs, alerts, runbooks and incident ownership are defined.
- [ ] Cost model and tagging are reviewed.
- [ ] Restore, multi-AZ and regional DR tests have evidence.
