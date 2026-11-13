package com.ramu.lld.orderfulfillment;

public final class OrderFulfillmentApplication {
    private OrderFulfillmentApplication() {}

    public static void main(String[] args) {
        var service = new OrderFulfillmentService();
        var created = service.acceptOrder("sample-customerId", "sample-orderId", "sample-quantity");
        System.out.println("Created: " + created);
        var progressed = service.dispatchOrder(created.id());
        System.out.println("Updated: " + progressed);
        System.out.println("Total orders: " + service.findAll().size());
    }
}
