package com.ramu.lld.shoppingcart;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new ShoppingCartService();
        var created = service.addItem("test-customerId", "test-productId", "test-quantity");
        assertEquals(Cart.Status.REQUESTED, created.status());
        var updated = service.checkout(created.id());
        assertEquals(Cart.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new ShoppingCartService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
