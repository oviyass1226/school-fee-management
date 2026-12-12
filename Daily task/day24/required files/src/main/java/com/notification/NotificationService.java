package com.notification;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationSender primarySender;
    private final NotificationSender smsSender;

    // Constructor injection: @Primary resolves primarySender (Email), @Qualifier selects smsSender (SMS)
    public NotificationService(NotificationSender primarySender,
                               @Qualifier("smsSender") NotificationSender smsSender) {
        this.primarySender = primarySender;
        this.smsSender = smsSender;
    }

    @PostConstruct
    public void init() {
        System.out.println("[LIFECYCLE] NotificationService @PostConstruct");
    }

    public void notifyAllChannels(String recipient, String message) {
        primarySender.send(recipient, message);
        smsSender.send(recipient, message);
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("[LIFECYCLE] NotificationService @PreDestroy");
    }
}
