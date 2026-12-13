package com.najah.service;

import com.najah.domain.Driver;

public interface DeliveryPricingStrategy {
    double calculateDeliveryCost(Driver driver);
}