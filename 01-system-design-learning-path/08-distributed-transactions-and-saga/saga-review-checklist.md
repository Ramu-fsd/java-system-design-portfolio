# Distributed Transactions and Saga Review Checklist

## Workflow design
- [ ] Business workflow is modelled as explicit states and transitions.
- [ ] Orchestration vs choreography choice is justified.
- [ ] Each local transaction has a clear owner.
- [ ] Saga progress is durably persisted.
- [ ] Terminal, retryable, compensation, and manual-review states are defined.

## Correctness
- [ ] Every command and step has stable identifiers.
- [ ] Participants are idempotent under duplicate delivery.
- [ ] Compensation is a domain operation, not assumed rollback.
- [ ] Irreversible external actions have recall/refund/reconciliation paths.
- [ ] Out-of-order and stale messages cannot overwrite newer state.
- [ ] Timeouts are treated as unknown outcomes where appropriate.

## Recovery
- [ ] Retry limits, backoff, and deadlines are defined.
- [ ] Failed compensation has an escalation path.
- [ ] Restart recovery can resume from durable state.
- [ ] External status can be queried/reconciled before resubmission.
- [ ] Manual actions are authorized and audited.

## Operations
- [ ] Active/stuck Saga counts and oldest age are monitored.
- [ ] Step latency, timeout, retry, and compensation metrics exist.
- [ ] Manual-review queues have ownership and SLAs.
- [ ] Runbooks cover stuck and unknown-outcome workflows.
- [ ] End-to-end audit and correlation identifiers are retained.
