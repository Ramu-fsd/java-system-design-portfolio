package com.ramu.lld.bankqueue;

public final class BankTokenQueueApplication {
    private BankTokenQueueApplication() {}

    public static void main(String[] args) {
        var service = new BankTokenQueueService();
        var created = service.issueToken("sample-customerId", "sample-serviceType", "sample-counterId");
        System.out.println("Created: " + created);
        var progressed = service.callNext(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total queues: " + service.findAll().size());
    }
}
