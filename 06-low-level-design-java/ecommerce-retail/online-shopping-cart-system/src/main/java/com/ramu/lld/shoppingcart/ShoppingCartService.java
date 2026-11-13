package com.ramu.lld.shoppingcart;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Application/domain service for Online shopping cart.
 *
 * The concurrent map protects the in-memory repository. In a production system,
 * uniqueness and state transitions must also be enforced transactionally in the database.
 */
public final class ShoppingCartService {
    private final Map<String, Cart> records = new ConcurrentHashMap<>();
    private final Clock clock;

    public ShoppingCartService() {
        this(Clock.systemUTC());
    }

    public ShoppingCartService(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    public Cart addItem(
            String customerId, String productId, String quantity) {
        String id = UUID.randomUUID().toString();
        Cart record = new Cart(
                id, customerId, productId, quantity,
                Cart.Status.REQUESTED, Instant.now(clock));
        records.put(id, record);
        return record;
    }

    /** Performs a guarded state transition; repeated transitions are rejected. */
    public Cart checkout(String id) {
        Objects.requireNonNull(id, "id");
        return records.compute(id, (key, current) -> {
            if (current == null) {
                throw new IllegalArgumentException("cart not found: " + id);
            }
            if (current.status() != Cart.Status.REQUESTED
                    && current.status() != Cart.Status.IN_PROGRESS) {
                throw new IllegalStateException("Cannot progress from " + current.status());
            }
            return new Cart(
                    current.id(), current.customerId(), current.productId(), current.quantity(),
                    Cart.Status.CONFIRMED, current.createdAt());
        });
    }

    public Cart findById(String id) {
        Cart record = records.get(Objects.requireNonNull(id, "id"));
        if (record == null) throw new IllegalArgumentException("cart not found: " + id);
        return record;
    }

    public List<Cart> findAll() {
        return records.values().stream()
                .sorted((a, b) -> a.createdAt().compareTo(b.createdAt()))
                .toList();
    }
}
