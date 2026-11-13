# Service Boundaries and Data Ownership — Order Management Platform

## Service catalogue

| Service | Responsibility | Data ownership |
|---|---|---|
| Order API | Order intake and idempotent command handling |
| Workflow Orchestrator | Saga state, deadlines, retries and compensation |
| Inventory/Allocation | Capacity and item allocation |
| Payment Adapter | Authorization, capture and refund |
| Fulfillment | Pick, pack, dispatch and delivery |
| Customer Communication | Order status notifications |

## Domain ownership

Order service owns order aggregate; orchestrator owns workflow execution state; allocation service owns capacity; payment adapter owns payment reference and state; fulfillment owns shipment lifecycle.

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
