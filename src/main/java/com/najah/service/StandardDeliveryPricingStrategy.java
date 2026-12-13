package com.najah.service;

import com.najah.domain.Driver;

public class StandardDeliveryPricingStrategy implements DeliveryPricingStrategy {
    @Override
    public double calculateDeliveryCost(Driver driver) {
        if (driver == null) {
            return 0.0;
        }
        return driver.getDistance() * 1.5;
    }
}