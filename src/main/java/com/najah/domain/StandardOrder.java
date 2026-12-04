package com.najah.domain;
import java.util.List;
public class StandardOrder extends Order{
    public StandardOrder(String orderId,User customer, Restaurant restuarant, List<OrderItem>items, String deliveryAddress){
        super(orderId,customer,restuarant,items,deliveryAddress);
    }
}
