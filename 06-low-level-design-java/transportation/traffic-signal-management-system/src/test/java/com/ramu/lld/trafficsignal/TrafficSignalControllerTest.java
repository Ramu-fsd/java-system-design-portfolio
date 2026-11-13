package com.ramu.lld.trafficsignal;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrafficSignalControllerTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new TrafficSignalController();
        var created = service.setPhase("test-junctionId", "test-approach", "test-durationSeconds");
        assertEquals(SignalPhase.Status.REQUESTED, created.status());
        var updated = service.advancePhase(created.id());
        assertEquals(SignalPhase.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new TrafficSignalController();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
