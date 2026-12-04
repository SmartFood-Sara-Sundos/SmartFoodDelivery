package com.najah.domain;

import java.time.LocalDateTime;
import java.util.List;

public class ScheduledOrder extends Order {
    private LocalDateTime scheduledTime;

    public ScheduledOrder(String orderId, User customer, Restaurant restuarant, List<OrderItem> items, String deliveryAddress, LocalDateTime scheduledTime) {
        super(orderId, customer, restuarant, items, deliveryAddress);
        if (scheduledTime == null || !scheduledTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Denid:Scheduled orders require a future delivery time");
        }
        this.scheduledTime=scheduledTime;
    }
    public LocalDateTime getScheduledTime(){
        return scheduledTime;
    }

}