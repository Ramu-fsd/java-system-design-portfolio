package com.ramu.lld.pos;

public final class PointOfSaleApplication {
    private PointOfSaleApplication() {}

    public static void main(String[] args) {
        var service = new PointOfSaleService();
        var created = service.createSale("sample-cashierId", "sample-sku", "sample-quantity");
        System.out.println("Created: " + created);
        var progressed = service.completeSale(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total sales: " + service.findAll().size());
    }
}
