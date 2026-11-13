package com.ramu.lld.cardispatch;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RideDispatchServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new RideDispatchService();
        var created = service.requestRide("test-riderId", "test-pickupZone", "test-driverId");
        assertEquals(RideRequest.Status.REQUESTED, created.status());
        var updated = service.assignDriver(created.id());
        assertEquals(RideRequest.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new RideDispatchService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
