package com.notification;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component("smsSender")
public class SmsNotificationSender implements NotificationSender {

    @PostConstruct
    public void init() {
        System.out.println("[LIFECYCLE] SmsNotificationSender @PostConstruct");
    }

    @Override
    public void send(String recipient, String message) {
        System.out.printf("[SMS -> %s] %s%n", recipient, message);
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("[LIFECYCLE] SmsNotificationSender @PreDestroy");
    }
}
