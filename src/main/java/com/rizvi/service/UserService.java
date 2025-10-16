package com.rizvi.service;

import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Scope;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;

@Service
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
public class UserService {
    private static int instanceCount = 0;
    private final String instanceId;
    
    public UserService() {
        instanceCount++;
        this.instanceId = "UserService-" + instanceCount + "-" + System.currentTimeMillis();
        System.out.println("🚀 UserService CONSTRUCTOR called. Total instances: " + instanceCount);
    }
    
    public void createUser(String username) {
        System.out.println("[" + instanceId + "] Creating user: " + username);
    }
    
    public String getInstanceInfo() {
        return "Instance: " + instanceId + " | Total instances: " + instanceCount;
    }
}