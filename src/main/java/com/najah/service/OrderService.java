
package com.najah.service;

import com.najah.domain.Order;
import com.najah.domain.OrderItem;
import com.najah.domain.Restaurant;

import java.util.HashMap;
import java.util.Map;

public class OrderService {
    private Map<String, Order> orderDatabase = new HashMap<>();

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(OrderService.class.getName());

    private static final String STATUS_CANCELLED = "Cancelled";

    private PricingService pricingService = new PricingService();

    public void setPricingStrategy(PricingStrategy strategy) {
        this.pricingService.setPricingStrategy(strategy);
    }

    public double getFinalReceipt(String orderId, com.najah.domain.Driver driver) {
        Order order = orderDatabase.get(orderId);

        if (order == null) {
            logger.warning("Error: Order not found.");
            return 0.0;
        }

        double finalPrice = pricingService.calculateTotalBill(order, driver);
        logger.info("Final Receipt for Order " + orderId + " is: " + finalPrice);

        return finalPrice;
    }

    public Order placeOrder(Order order) {
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException(
                    "Rejected:Empty orders are not allowed");
        }

        for (OrderItem item : order.getItems()) {
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Rejected:Invalid quantity");
            }

            if (!item.getMenuItem().isAvailable()) {
                throw new IllegalArgumentException(
                        "Rejected:Item " + item.getMenuItem().getName()
                                + " is unavailable");
            }
        }

        Restaurant restaurant = order.getRestaurant();
        if (!restaurant.isOpen()) {
            throw new IllegalArgumentException("Rejected:Restaurant is closed");
        }

        if (order.getDeliveryAddress() == null
                || order.getDeliveryAddress().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Rejected:Invalid delivery address");
        }

        if (!restaurant.getDeliveryZones().contains(order.getDeliveryAddress())) {
            throw new IllegalArgumentException(
                    "Rejected:Restaurant does not deliver to this address");
        }

        if (order.getTotalAmount() < restaurant.getMinimumOrderValue()) {
            throw new IllegalArgumentException(
                    "Rejected:Order total is below the minimum value");
        }

        orderDatabase.put(order.getOrderId(), order);
        return order;
    }

    public boolean cancelOrder(String orderId) {
        Order order = orderDatabase.get(orderId);

        if (order == null) {
            return false;
        }

        if (order.getStatus().equals("Pending")) {
            order.updateStatus(STATUS_CANCELLED);
            logger.info("Order " + orderId + " has been cancelled.");
            return true;
        } else {
            logger.warning("Error: Order cannot be cancelled because its status is "
                    + order.getStatus());
            return false;
        }
    }

    public void updateOrderStatus(Order order, String newStatus) {
        order.updateStatus(newStatus);
    }

    public void payForOrder(Order order, double amountPaid,
                            PaymentService paymentService) {
        if (order.isPaid()) {
            throw new IllegalArgumentException(
                    "Denied: Order is already paid");
        }

        if (paymentService.processPayment(amountPaid)) {
            order.setPaid(true);
        } else {
            throw new IllegalArgumentException(
                    "Denied: Payment processing failed");
        }
    }
}
