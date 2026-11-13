package com.ramu.lld.hotelbooking;

public final class HotelBookingApplication {
    private HotelBookingApplication() {}

    public static void main(String[] args) {
        var service = new HotelBookingService();
        var created = service.reserveRoom("sample-guestId", "sample-roomType", "sample-roomId");
        System.out.println("Created: " + created);
        var progressed = service.checkIn(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total reservations: " + service.findAll().size());
    }
}
