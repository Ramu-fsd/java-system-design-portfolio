package com.ramu.lld.cinemabooking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CinemaBookingServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new CinemaBookingService();
        var created = service.bookSeat("test-customerId", "test-showId", "test-seatId");
        assertEquals(SeatBooking.Status.REQUESTED, created.status());
        var updated = service.confirmBooking(created.id());
        assertEquals(SeatBooking.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new CinemaBookingService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
