# Banking & Fintech — Solution Architect Interview Guide

1. How do you identify the system of record in a banking ecosystem?
2. How do you prevent duplicate payments when clients retry after timeouts?
3. Why should payment orchestration not directly update ledger tables?
4. How do authorization, clearing, settlement and reconciliation differ?
5. Where do you require strong consistency and where is eventual consistency acceptable?
6. How would you secure browser-to-API and service-to-service communication?
7. How do you handle processor or banking partner outages?
8. How do you design idempotent event consumers and transactional outbox?
9. How do you define TPS, latency, RTO/RPO and capacity guardrails?
10. How do you operate a multi-AZ service and prove regional DR readiness?
11. How do you protect PII and financial data in logs, events and analytics?
12. How do you introduce a new service without disrupting legacy core banking?
13. How do you govern API and event schema changes across teams?
14. How do you reconcile internal payment state with external processor reports?
15. What evidence would you require before approving production go-live?

For each answer: state the business requirement, identify invariants and boundaries, present the design, explain alternatives and trade-offs, then describe failure tests and operational evidence.
