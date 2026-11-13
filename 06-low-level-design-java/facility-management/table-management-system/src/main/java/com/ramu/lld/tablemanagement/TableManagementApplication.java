package com.ramu.lld.tablemanagement;

public final class TableManagementApplication {
    private TableManagementApplication() {}

    public static void main(String[] args) {
        var service = new TableManagementService();
        var created = service.reserveTable("sample-guestId", "sample-tableId", "sample-partySize");
        System.out.println("Created: " + created);
        var progressed = service.seatGuests(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total reservations: " + service.findAll().size());
    }
}
