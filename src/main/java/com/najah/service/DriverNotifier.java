package com.najah.service;

public class DriverNotifier implements OrderObserver {
    private EmailService emailService;
    private String driverEmail;

    public DriverNotifier(EmailService emailService, String driverEmail) {
        this.emailService = emailService;
        this.driverEmail = driverEmail;
    }

    @Override
    public void update(String message) {
        emailService.sendEmail(driverEmail, "Smart Food Delivery - Driver Notification", message);
    }
}