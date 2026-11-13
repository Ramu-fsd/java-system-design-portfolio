package com.ramu.lld.warehouseslot;

public final class WarehouseSlotApplication {
    private WarehouseSlotApplication() {}

    public static void main(String[] args) {
        var service = new WarehouseSlotService();
        var created = service.assignSlot("sample-itemId", "sample-warehouseId", "sample-slotId");
        System.out.println("Created: " + created);
        var progressed = service.releaseSlot(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total slots: " + service.findAll().size());
    }
}
