# Service Boundaries and Data Ownership — E-commerce Microservices Platform

## Service catalogue

| Service | Responsibility | Data ownership |
|---|---|---|
| Catalog Service | Product descriptions, categories and attributes |
| Pricing Service | Price rules, promotions and tax estimates |
| Cart Service | Customer cart state |
| Order Service | Order aggregate and lifecycle |
| Inventory Service | Stock reservation and release |
| Payment Service | Authorization, capture and refund |
| Fulfillment Service | Shipment and delivery workflow |

## Domain ownership

Catalog owns product content; Pricing owns price rules; Cart owns cart state; Order owns order lifecycle; Inventory owns stock and reservations; Payment owns payment attempts; Fulfillment owns shipment state.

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
