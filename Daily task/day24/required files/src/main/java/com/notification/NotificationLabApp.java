package com.notification;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.notification")
public class NotificationLabApp {

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(NotificationLabApp.class)) {

            NotificationService service1 = ctx.getBean(NotificationService.class);
            NotificationService service2 = ctx.getBean(NotificationService.class);

            System.out.println("\n=== 1. Constructor Injection (@Primary vs @Qualifier) ===");
            service1.notifyAllChannels("aarav@school.edu", "Term fee invoice generated.");

            System.out.println("\n=== 2. Singleton vs Prototype Identity Hash Codes ===");
            System.out.println("Singleton NotificationService #1: " + System.identityHashCode(service1));
            System.out.println("Singleton NotificationService #2: " + System.identityHashCode(service2));
            System.out.println("Same singleton instance? " + (service1 == service2));

            PrototypeAuditToken t1 = ctx.getBean(PrototypeAuditToken.class);
            PrototypeAuditToken t2 = ctx.getBean(PrototypeAuditToken.class);
            System.out.println("Prototype Token #1: " + System.identityHashCode(t1));
            System.out.println("Prototype Token #2: " + System.identityHashCode(t2));
            System.out.println("Same prototype instance? " + (t1 == t2));
            System.out.println();
        }
    }
}
