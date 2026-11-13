package com.ramu.lld.inventory;

public final class InventoryApplication {
    private InventoryApplication() {}

    public static void main(String[] args) {
        var service = new InventoryService();
        var created = service.receiveStock("sample-sku", "sample-warehouseId", "sample-quantity");
        System.out.println("Created: " + created);
        var progressed = service.reserveStock(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total inventorys: " + service.findAll().size());
    }
}
