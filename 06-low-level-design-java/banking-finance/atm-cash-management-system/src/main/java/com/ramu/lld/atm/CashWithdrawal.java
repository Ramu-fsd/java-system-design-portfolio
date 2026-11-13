package com.ramu.lld.atm;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable domain snapshot for cash withdrawal.
 * State changes are performed by the domain service and represented by a new value.
 */
public record CashWithdrawal(
        String id,
        String accountId,
        String amount,
        String availableBalance,
        Status status,
        Instant createdAt
) {
    public CashWithdrawal {
        id = requireText(id, "id");
        accountId = requireText(accountId, "accountId");
        amount = requireText(amount, "amount");
        availableBalance = requireText(availableBalance, "availableBalance");
        Objects.requireNonNull(status, "status");
        Objects.requireNonNull(createdAt, "createdAt");
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }

    public enum Status {
        REQUESTED, CONFIRMED, IN_PROGRESS, COMPLETED, CANCELLED
    }
}
