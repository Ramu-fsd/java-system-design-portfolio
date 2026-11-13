package com.ramu.lld.seatallocation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExamSeatAllocationServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new ExamSeatAllocationService();
        var created = service.allocateSeat("test-studentId", "test-examId", "test-seatId");
        assertEquals(ExamSeatAllocation.Status.REQUESTED, created.status());
        var updated = service.confirmAllocation(created.id());
        assertEquals(ExamSeatAllocation.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new ExamSeatAllocationService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
