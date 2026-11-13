package com.ramu.lld.attendance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AttendanceServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new AttendanceService();
        var created = service.markPresent("test-studentId", "test-classId", "test-attendanceDate");
        assertEquals(AttendanceRecord.Status.REQUESTED, created.status());
        var updated = service.markAbsent(created.id());
        assertEquals(AttendanceRecord.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new AttendanceService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
