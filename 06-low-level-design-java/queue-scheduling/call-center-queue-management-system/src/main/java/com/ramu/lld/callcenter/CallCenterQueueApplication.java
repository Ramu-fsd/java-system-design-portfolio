package com.ramu.lld.callcenter;

public final class CallCenterQueueApplication {
    private CallCenterQueueApplication() {}

    public static void main(String[] args) {
        var service = new CallCenterQueueService();
        var created = service.enqueueCall("sample-customerId", "sample-skill", "sample-agentId");
        System.out.println("Created: " + created);
        var progressed = service.assignNext(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total calls: " + service.findAll().size());
    }
}
