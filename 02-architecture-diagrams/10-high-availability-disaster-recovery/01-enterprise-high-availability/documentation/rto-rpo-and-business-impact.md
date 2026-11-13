# RTO, RPO and Business Impact — Enterprise High Availability Architecture

## Definitions
- **RTO (Recovery Time Objective):** Maximum targeted time to restore a service after disruption.
- **RPO (Recovery Point Objective):** Maximum targeted data loss measured in time.
- **MTD (Maximum Tolerable Downtime):** Maximum period a business process can remain unavailable before unacceptable impact.
- **MTTR:** Mean time to repair/restore, an observed operational measure rather than a business objective.

## Set objectives by business capability
| Capability | RTO target | RPO target | Business rationale / owner |
|---|---|---|---|
| Customer authentication | To be agreed | To be agreed | Customer access and fraud controls |
| Payment initiation | To be agreed | To be agreed | Prevent duplicate/lost instructions |
| Ledger posting | To be agreed | To be agreed | Financial integrity and reconciliation |
| Statements/reporting | To be agreed | To be agreed | May tolerate delayed availability |
| Analytics | To be agreed | To be agreed | Depends on freshness and business use |

Do not copy generic numbers into a production design. Agree objectives with business, risk, compliance, data and platform owners, then prove them through tests.

## Dependency analysis
Map DNS, identity, network, KMS/HSM, Vault, database, broker, external payment rails, certificates and deployment control planes. A recovered application is not useful if critical dependencies are unavailable.
