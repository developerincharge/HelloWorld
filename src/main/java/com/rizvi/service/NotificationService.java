package com.rizvi.service;

import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Scope;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;

@Service
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class NotificationService {
    private static int instanceCount = 0;
    private final String instanceId;
    
    public NotificationService() {
        instanceCount++;
        this.instanceId = "NotificationService-" + instanceCount + "-" + System.currentTimeMillis();
        System.out.println("🔔 NotificationService CONSTRUCTOR called. Total instances: " + instanceCount);
    }
    
    public void sendNotification(String message) {
        System.out.println("[" + instanceId + "] Sending notification: " + message);
    }
    
    public String getInstanceInfo() {
        return "Instance: " + instanceId + " | Total instances: " + instanceCount;
    }
}