package com.rizvi.service;

import com.rizvi.datasource.DatabaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Scope;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;

@Service
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
public class OrderService {
    private final UserService userService;
    private final NotificationService notificationService;
    private final DatabaseService databaseService;
    private static int instanceCount = 0;
    private final String instanceId;
    
    @Autowired
    public OrderService(UserService userService, 
                       NotificationService notificationService,
                       DatabaseService databaseService) {
        instanceCount++;
        this.instanceId = "OrderService-" + instanceCount + "-" + System.currentTimeMillis();
        this.userService = userService;
        this.notificationService = notificationService;
        this.databaseService = databaseService;
        
        System.out.println("🛒 OrderService CONSTRUCTOR called. Total instances: " + instanceCount);
        System.out.println("    Injected UserService: " + userService.getInstanceInfo());
        System.out.println("    Injected NotificationService: " + notificationService.getInstanceInfo());
        System.out.println("    Injected DatabaseService: " + databaseService.getInstanceInfo());
    }
    
    public void processOrder(String orderId) {
        System.out.println("[" + instanceId + "] Processing order: " + orderId);
        userService.createUser("user-from-order-" + orderId);
        notificationService.sendNotification("Order " + orderId + " processed");
        databaseService.connect();
    }
    
    public String getInstanceInfo() {
        return "Instance: " + instanceId;
    }
}