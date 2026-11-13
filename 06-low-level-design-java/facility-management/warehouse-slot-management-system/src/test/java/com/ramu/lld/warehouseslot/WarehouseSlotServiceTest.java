package com.ramu.lld.warehouseslot;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WarehouseSlotServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new WarehouseSlotService();
        var created = service.assignSlot("test-itemId", "test-warehouseId", "test-slotId");
        assertEquals(SlotAssignment.Status.REQUESTED, created.status());
        var updated = service.releaseSlot(created.id());
        assertEquals(SlotAssignment.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new WarehouseSlotService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
