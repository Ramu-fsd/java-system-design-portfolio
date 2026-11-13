package com.ramu.lld.parking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ParkingServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new ParkingService();
        var created = service.parkVehicle("test-vehicleNumber", "test-vehicleType", "test-slotId");
        assertEquals(ParkingTicket.Status.REQUESTED, created.status());
        var updated = service.releaseVehicle(created.id());
        assertEquals(ParkingTicket.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new ParkingService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
