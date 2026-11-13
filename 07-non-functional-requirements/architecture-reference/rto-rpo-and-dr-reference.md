# RTO, RPO and Disaster Recovery Reference

- RTO: maximum acceptable time to restore a service or capability after disruption.
- RPO: maximum acceptable data loss measured in time.
- Backup/restore: recover from protected backups.
- Pilot light: minimal core services remain available.
- Warm standby: reduced-capacity environment is running and can be scaled.
- Active-active: multiple sites serve traffic, requiring explicit consistency, conflict, routing, and failover design.

Multi-AZ is not equivalent to multi-region DR. Test restore, failover, failback, data reconciliation, identity, DNS, secrets, and external connectivity.
