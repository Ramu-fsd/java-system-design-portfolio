package com.ramu.lld.jobscheduler;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BuildJobSchedulerTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new BuildJobScheduler();
        var created = service.scheduleBuild("test-repository", "test-branch", "test-agentId");
        assertEquals(BuildJob.Status.REQUESTED, created.status());
        var updated = service.startBuild(created.id());
        assertEquals(BuildJob.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new BuildJobScheduler();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
