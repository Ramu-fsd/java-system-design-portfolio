package com.ramu.lld.hotelbooking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HotelBookingServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new HotelBookingService();
        var created = service.reserveRoom("test-guestId", "test-roomType", "test-roomId");
        assertEquals(RoomReservation.Status.REQUESTED, created.status());
        var updated = service.checkIn(created.id());
        assertEquals(RoomReservation.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new HotelBookingService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
