package com.ramu.lld.atm;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for ATM cash management.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class CashWithdrawalService {
    private final Map<String, CashWithdrawal> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public CashWithdrawalService() {
        this(Clock.systemUTC());
    }

    public CashWithdrawalService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public CashWithdrawal withdraw(
            String accountId, String amount, String availableBalance) {
        String id = UUID.randomUUID().toString();
        CashWithdrawal record = new CashWithdrawal(
                id, accountId, amount, availableBalance,
                CashWithdrawal.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public CashWithdrawal dispense(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("cash not found: " + id);
            }
            if (current.status() != CashWithdrawal.Status.REQUESTED
                    && current.status() != CashWithdrawal.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new CashWithdrawal(
                    current.id(), current.accountId(), current.amount(), current.availableBalance(),
                    CashWithdrawal.Status.CONFIRMED, current.createdAt());
        });
    }

    public CashWithdrawal findById(String id) {
        CashWithdrawal record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("cash not found: " + id);
        return record;
    }

    public List<CashWithdrawal> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
