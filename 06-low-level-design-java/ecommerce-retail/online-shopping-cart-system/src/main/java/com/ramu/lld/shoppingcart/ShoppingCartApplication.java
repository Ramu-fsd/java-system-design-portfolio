package com.ramu.lld.shoppingcart;

public final class ShoppingCartApplication {
    private ShoppingCartApplication() {}

    public static void main(String[] args) {
        var service = new ShoppingCartService();
        var created = service.addItem("sample-customerId", "sample-productId", "sample-quantity");
        System.out.println("Created: " + created);
        var progressed = service.checkout(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total carts: " + service.findAll().size());
    }
}
