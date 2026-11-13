package com.ramu.lld.inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new InventoryService();
        var created = service.receiveStock("test-sku", "test-warehouseId", "test-quantity");
        assertEquals(StockItem.Status.REQUESTED, created.status());
        var updated = service.reserveStock(created.id());
        assertEquals(StockItem.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new InventoryService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
