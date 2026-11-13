# Capacity Planning Reference

Average TPS = volume / seconds in period. Peak TPS requires observed or approved peak factor. Little's Law estimates in-flight concurrency as arrival rate × time in system.

Include retries, fan-out, cache misses, DB operations per request, event amplification, retention, replication, backups, and failover headroom. Validate the model using representative load tests and production telemetry.
