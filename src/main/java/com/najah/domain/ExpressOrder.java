package com.najah.domain;

import java.util.List;

public class ExpressOrder extends Order{
    private double expressDeliveryFee;

    public ExpressOrder(String orderId, User customer, Restaurant restuarant, List<OrderItem> items, String deliveryAddress){
        this(orderId,customer,restuarant,items,deliveryAddress,3.0);
    }
    public ExpressOrder(String orderId, User customer, Restaurant restuarant, List<OrderItem> items, String deliveryAddress,double expressDeliveryFee){
        super(orderId,customer,restuarant,items,deliveryAddress);
        this.expressDeliveryFee=expressDeliveryFee;
    }

    public double getExpressDeliveryFee(){
        return expressDeliveryFee;
    }
    @Override
    public double getAdditionalFee(){
        return expressDeliveryFee;
    }
    @Override
    public double getTotalAmount(){
        return super.getTotalAmount()+expressDeliveryFee;
    }
}
