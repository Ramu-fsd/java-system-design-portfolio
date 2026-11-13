package com.ramu.lld.atm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CashWithdrawalServiceTest {
    @Test
    void createsAndProgressesRecord() {
        var service = new CashWithdrawalService();
        var created = service.withdraw("test-accountId", "test-amount", "test-availableBalance");
        assertEquals(CashWithdrawal.Status.REQUESTED, created.status());
        var updated = service.dispense(created.id());
        assertEquals(CashWithdrawal.Status.CONFIRMED, updated.status());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void rejectsUnknownIdentifier() {
        var service = new CashWithdrawalService();
        assertThrows(IllegalArgumentException.class, () -> service.findById("missing"));
    }
}
