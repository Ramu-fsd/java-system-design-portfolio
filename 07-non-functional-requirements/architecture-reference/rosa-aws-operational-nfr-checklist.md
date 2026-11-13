# ROSA / OpenShift on AWS — Operational NFR Checklist

- Define pod requests/limits and validate JVM heap/container memory alignment.
- Configure readiness and liveness probes for distinct purposes.
- Set HPA metrics and min/max replicas; test scale-up delay and scale-down stabilization.
- Use topology spread and disruption budgets where appropriate.
- Validate ingress/load balancer behavior, TLS, DNS, network policies, and service identity.
- Externalize secrets and integrate approved rotation/certificate lifecycle.
- Monitor pod restarts, throttling, OOM kills, JVM GC, thread pools, DB pools, Kafka lag, and downstream latency.
- Ensure application scaling does not exceed database or partner API capacity.
