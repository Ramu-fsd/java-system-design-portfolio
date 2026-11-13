package com.ramu.lld.atm;

public final class CashWithdrawalApplication {
    private CashWithdrawalApplication() {}

    public static void main(String[] args) {
        var service = new CashWithdrawalService();
        var created = service.withdraw("sample-accountId", "sample-amount", "sample-availableBalance");
        System.out.println("Created: " + created);
        var progressed = service.dispense(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total cashs: " + service.findAll().size());
    }
}
