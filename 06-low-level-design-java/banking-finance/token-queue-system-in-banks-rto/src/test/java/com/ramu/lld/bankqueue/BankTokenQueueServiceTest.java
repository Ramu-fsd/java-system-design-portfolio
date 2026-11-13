package com.ramu.lld.bankqueue;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankTokenQueueServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new BankTokenQueueService();
        var created = service.issueToken("test-customerId", "test-serviceType", "test-counterId");
        assertEquals(ServiceToken.Status.REQUESTED, created.status());
        var updated = service.callNext(created.id());
        assertEquals(ServiceToken.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new BankTokenQueueService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
