# Service Boundaries and Data Ownership — Banking Microservices Platform

## Service catalogue

| Service | Responsibility | Data ownership |
|---|---|---|
| Customer Service | Customer profile and KYC references |
| Account Service | Account status and account query APIs |
| Payment Service | Transfer initiation and payment lifecycle |
| Ledger Service | Authoritative immutable postings and balance invariants |
| Notification Service | Email/SMS/push delivery |
| Fraud/Risk Adapter | Risk decision integration |

## Domain ownership

Customer owns customer profile; Account owns account metadata/status; Payment owns transfer workflow; Ledger owns immutable financial entries. The authoritative account/ledger ownership must be agreed with any existing core banking platform.

## Boundary rules

1. The owning service is the only service allowed to mutate its aggregate.
2. Other services use APIs or consume published events; they do not query another service's tables.
3. A service publishes business facts after its local transaction commits.
4. Read models may be built for query needs, but their freshness and rebuild strategy must be explicit.
5. Shared reference data needs a named owner and distribution contract.

## Questions to resolve during detailed design

- Which invariants must be enforced in one local transaction?
- Which operations are commands versus queries?
- Which data is authoritative and which is a projection/cache?
- What is the deletion, retention and audit policy?
- How are schema migrations rolled out without breaking older consumers?
