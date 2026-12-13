package com.najah.domain;

import com.najah.service.DateTimeService;
import java.time.LocalDateTime;
import java.util.List;

public class ScheduledOrder extends Order {
    private LocalDateTime scheduledTime;

    public ScheduledOrder(String orderId, User customer, Restaurant restaurant, List<OrderItem> items, String deliveryAddress, LocalDateTime scheduledTime) {
        this(orderId, customer, restaurant, items, deliveryAddress, scheduledTime, () -> LocalDateTime.now());
    }

    public ScheduledOrder(String orderId, User customer, Restaurant restaurant, List<OrderItem> items, String deliveryAddress, LocalDateTime scheduledTime, DateTimeService dateTimeService) {
        super(orderId, customer, restaurant, items, deliveryAddress);
        LocalDateTime now = (dateTimeService != null) ? dateTimeService.getCurrentDateTime() : LocalDateTime.now();
        if (scheduledTime == null || !scheduledTime.isAfter(now)) {
            throw new IllegalArgumentException("Denid:Scheduled orders require a future delivery time");
        }
        this.scheduledTime = scheduledTime;
    }

    public LocalDateTime getScheduledTime(){
        return scheduledTime;
    }
}