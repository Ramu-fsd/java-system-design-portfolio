package com.ramu.lld.callcenter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CallCenterQueueServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new CallCenterQueueService();
        var created = service.enqueueCall("test-customerId", "test-skill", "test-agentId");
        assertEquals(CallTicket.Status.REQUESTED, created.status());
        var updated = service.assignNext(created.id());
        assertEquals(CallTicket.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new CallCenterQueueService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
