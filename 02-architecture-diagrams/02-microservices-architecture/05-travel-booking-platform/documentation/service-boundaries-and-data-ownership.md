# Service Boundaries and Data Ownership — Travel Booking Platform

## Service catalogue

| Service | Responsibility | Data ownership |
|---|---|---|
| Search/Aggregation | Search results from internal and supplier sources |
| Inventory/Availability | Availability snapshots and capacity |
| Reservation | Time-bound holds and expiry |
| Booking | Confirmed booking aggregate |
| Payment | Authorization, capture and refund |
| Supplier Adapter | Airline, hotel and transport integrations |
| Notification | Booking and itinerary messages |

## Domain ownership

Search owns search aggregation cache; Availability owns local inventory view; Reservation owns holds; Booking owns confirmed itinerary; Payment owns payment lifecycle; Supplier Adapter owns external mapping and request correlation.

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
