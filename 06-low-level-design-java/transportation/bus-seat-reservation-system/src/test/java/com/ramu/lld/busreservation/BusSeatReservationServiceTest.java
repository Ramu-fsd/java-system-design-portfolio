package com.ramu.lld.busreservation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BusSeatReservationServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new BusSeatReservationService();
        var created = service.reserveSeat("test-passengerId", "test-routeId", "test-seatNumber");
        assertEquals(BusSeatBooking.Status.REQUESTED, created.status());
        var updated = service.confirmBooking(created.id());
        assertEquals(BusSeatBooking.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new BusSeatReservationService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
