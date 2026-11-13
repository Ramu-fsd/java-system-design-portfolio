package com.ramu.lld.busreservation;

public final class BusSeatReservationApplication {
    private BusSeatReservationApplication() {}

    public static void main(String[] args) {
        var service = new BusSeatReservationService();
        var created = service.reserveSeat("sample-passengerId", "sample-routeId", "sample-seatNumber");
        System.out.println("Created: " + created);
        var progressed = service.confirmBooking(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total bookings: " + service.findAll().size());
    }
}
