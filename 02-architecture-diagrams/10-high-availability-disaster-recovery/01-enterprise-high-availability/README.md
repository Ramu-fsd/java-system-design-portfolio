# Enterprise High Availability Architecture

A highly available enterprise application architecture using fault isolation, redundant application instances, multi-AZ data services, health-based traffic management and dependency resilience.

## Included assets
- `diagrams/high-level-ha-dr-architecture.drawio` — editable topology and recovery boundary view.
- `diagrams/failover-and-recovery-flow.drawio` — editable failure/recovery flow.
- `mermaid/high-level-ha-dr-architecture.mmd` — text-based architecture.
- `mermaid/failover-or-recovery-sequence.mmd` — sequence view.
- `documentation/` — overview, RTO/RPO, resilience, security, operations, testing and ADRs.

## Architecture summary
Users enter through DNS and edge controls. Traffic is distributed to healthy application instances across availability zones. Stateless Java services run on ROSA/OpenShift on AWS with replica spreading and disruption controls. Data services use supported HA configurations, while queues, caches and downstream dependencies have explicit failure behavior.

## Key principle
High availability is an end-to-end property. Redundant pods do not help if the database, DNS, identity provider, network path or a shared downstream dependency remains a single point of failure.
