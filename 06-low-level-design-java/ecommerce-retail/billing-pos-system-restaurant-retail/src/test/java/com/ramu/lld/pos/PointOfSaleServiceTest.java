package com.ramu.lld.pos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PointOfSaleServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new PointOfSaleService();
        var created = service.createSale("test-cashierId", "test-sku", "test-quantity");
        assertEquals(Sale.Status.REQUESTED, created.status());
        var updated = service.completeSale(created.id());
        assertEquals(Sale.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new PointOfSaleService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
