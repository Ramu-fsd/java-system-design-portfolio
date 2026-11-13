package com.ramu.lld.parking;

public final class ParkingApplication {
    private ParkingApplication() {}

    public static void main(String[] args) {
        var service = new ParkingService();
        var created = service.parkVehicle("sample-vehicleNumber", "sample-vehicleType", "sample-slotId");
        System.out.println("Created: " + created);
        var progressed = service.releaseVehicle(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total parkings: " + service.findAll().size());
    }
}
