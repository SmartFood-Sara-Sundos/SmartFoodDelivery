package com.najah.service;

public class RestaurantNotifier implements OrderObserver {
    private EmailService emailService;
    private String restaurantEmail;

    public RestaurantNotifier(EmailService emailService, String restaurantEmail) {
        this.emailService = emailService;
        this.restaurantEmail = restaurantEmail;
    }

    @Override
    public void update(String message) {
        emailService.sendEmail(restaurantEmail, "Smart Food Delivery - Restaurant Notification", message);
    }
}