package com.ramu.lld.cinemabooking;

public final class CinemaBookingApplication {
    private CinemaBookingApplication() {}

    public static void main(String[] args) {
        var service = new CinemaBookingService();
        var created = service.bookSeat("sample-customerId", "sample-showId", "sample-seatId");
        System.out.println("Created: " + created);
        var progressed = service.confirmBooking(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total bookings: " + service.findAll().size());
    }
}
