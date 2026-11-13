# Service Boundaries and Data Ownership — Insurance Platform

## Service catalogue

| Service | Responsibility | Data ownership |
|---|---|---|
| Customer/Party | Insured, claimant, beneficiary and party references |
| Product & Rating | Product configuration and premium calculation |
| Underwriting | Risk assessment and decision workflow |
| Policy | Policy lifecycle, coverage and endorsements |
| Premium/Billing | Invoices, collections and refunds |
| Claims | Claim intake, assessment and settlement workflow |
| Document Service | Secure document metadata and storage integration |
| Partner Adapter | External broker, repairer and assessor integrations |

## Domain ownership

Party owns party references; Product/Rating owns rating rules; Underwriting owns decision records; Policy owns policy/coverage; Billing owns premium accounts; Claims owns claim aggregate; Document Service owns document metadata and access policy.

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
