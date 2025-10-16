package com.rizvi.service;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

@Component
public class SmartOrderService {

    private final UserService userService; // Singleton
    private final ObjectProvider<NotificationService> notificationServiceProvider; // Prototype

    public SmartOrderService(UserService userService,
                             ObjectProvider<NotificationService> notificationServiceProvider) {
        this.userService = userService;
        this.notificationServiceProvider = notificationServiceProvider;
        System.out.println("SmartOrderService created with ObjectProvider for prototypes");
    }

    public void processOrder(String orderId) {
        System.out.println("Processing order: " + orderId);

        // Get fresh prototype instance
        NotificationService notifier = notificationServiceProvider.getObject();
        notifier.sendNotification("Order " + orderId + " started");

        userService.createUser("user-for-" + orderId);

        // Another fresh instance for different purpose
        NotificationService completer = notificationServiceProvider.getObject();
        completer.sendNotification("Order " + orderId + " completed");
    }
}
