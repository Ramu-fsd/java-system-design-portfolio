package com.ramu.lld.bedmanagement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HospitalBedManagementServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new HospitalBedManagementService();
        var created = service.allocateBed("test-patientId", "test-wardId", "test-bedId");
        assertEquals(BedAllocation.Status.REQUESTED, created.status());
        var updated = service.dischargePatient(created.id());
        assertEquals(BedAllocation.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new HospitalBedManagementService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
