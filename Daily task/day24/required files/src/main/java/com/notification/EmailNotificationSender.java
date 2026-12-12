package com.notification;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("emailSender")
@Primary
public class EmailNotificationSender implements NotificationSender {

    @PostConstruct
    public void init() {
        System.out.println("[LIFECYCLE] EmailNotificationSender @PostConstruct");
    }

    @Override
    public void send(String recipient, String message) {
        System.out.printf("[EMAIL -> %s] %s%n", recipient, message);
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("[LIFECYCLE] EmailNotificationSender @PreDestroy");
    }
}
