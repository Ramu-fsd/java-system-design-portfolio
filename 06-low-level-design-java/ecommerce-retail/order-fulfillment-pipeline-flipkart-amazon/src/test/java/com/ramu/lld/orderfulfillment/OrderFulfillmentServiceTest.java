package com.ramu.lld.orderfulfillment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderFulfillmentServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new OrderFulfillmentService();
        var created = service.acceptOrder("test-customerId", "test-orderId", "test-quantity");
        assertEquals(FulfillmentOrder.Status.REQUESTED, created.status());
        var updated = service.dispatchOrder(created.id());
        assertEquals(FulfillmentOrder.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new OrderFulfillmentService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
