# Ledger Data Model – Illustrative PostgreSQL Schema

> Educational starting point only. This is not production-ready ledger DDL. Currency precision, account balance model, accounting rules, partitioning, audit, concurrency and jurisdiction-specific requirements must be designed and reviewed.

```sql
CREATE TABLE transfer (
    transfer_id       UUID PRIMARY KEY,
    customer_id       UUID NOT NULL,
    idempotency_scope VARCHAR(150) NOT NULL,
    idempotency_key   VARCHAR(200) NOT NULL,
    request_hash      VARCHAR(128) NOT NULL,
    amount            NUMERIC(20, 4) NOT NULL CHECK (amount > 0),
    currency          CHAR(3) NOT NULL,
    status            VARCHAR(30) NOT NULL,
    created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (idempotency_scope, idempotency_key)
);

CREATE TABLE journal_entry (
    entry_id       UUID PRIMARY KEY,
    transfer_id    UUID NOT NULL REFERENCES transfer(transfer_id),
    account_id     UUID NOT NULL,
    entry_type     VARCHAR(10) NOT NULL
                   CHECK (entry_type IN ('DEBIT', 'CREDIT')),
    amount         NUMERIC(20, 4) NOT NULL CHECK (amount > 0),
    currency       CHAR(3) NOT NULL,
    posting_date   DATE NOT NULL,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_journal_account_date
    ON journal_entry (account_id, posting_date DESC, created_at DESC);

CREATE INDEX idx_journal_transfer
    ON journal_entry (transfer_id);

CREATE TABLE outbox_event (
    event_id       UUID PRIMARY KEY,
    aggregate_id   UUID NOT NULL,
    event_type     VARCHAR(120) NOT NULL,
    payload        JSONB NOT NULL,
    publish_status VARCHAR(20) NOT NULL DEFAULT 'NEW',
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    published_at   TIMESTAMPTZ
);

CREATE INDEX idx_outbox_unpublished
    ON outbox_event (created_at)
    WHERE publish_status = 'NEW';
```

## Required additional safeguards

- Enforce journal-level debit/credit balancing within the posting transaction or a database-enforced posting procedure.
- Prevent updates/deletes to posted journal entries through permissions and controlled procedures.
- Define account currency and posting rules.
- Model reversals as new linked entries.
- Add unique business constraints to prevent duplicate posting.
- Consider row locking / optimistic concurrency for balance and hold updates.
- Define partitioning and retention only after query and operational requirements are known.
- Store sensitive identifiers securely and minimize them in event payloads.
