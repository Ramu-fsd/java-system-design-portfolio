package com.ramu.lld.tablemanagement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TableManagementServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new TableManagementService();
        var created = service.reserveTable("test-guestId", "test-tableId", "test-partySize");
        assertEquals(TableReservation.Status.REQUESTED, created.status());
        var updated = service.seatGuests(created.id());
        assertEquals(TableReservation.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new TableManagementService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
