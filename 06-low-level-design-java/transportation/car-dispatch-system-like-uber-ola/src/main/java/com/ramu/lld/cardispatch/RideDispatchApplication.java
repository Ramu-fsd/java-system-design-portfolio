package com.ramu.lld.cardispatch;

public final class RideDispatchApplication {
    private RideDispatchApplication() {}

    public static void main(String[] args) {
        var service = new RideDispatchService();
        var created = service.requestRide("sample-riderId", "sample-pickupZone", "sample-driverId");
        System.out.println("Created: " + created);
        var progressed = service.assignDriver(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total rides: " + service.findAll().size());
    }
}
