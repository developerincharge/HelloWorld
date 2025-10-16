package com.rizvi.datasource;

import org.springframework.stereotype.Service;

@Service
public class DatabaseService {
    private static int instanceCount = 0;
    private final String instanceId;
    
    public DatabaseService() {
        instanceCount++;
        this.instanceId = "DatabaseService-" + instanceCount + "-" + System.currentTimeMillis();
        System.out.println("💾 DatabaseService CONSTRUCTOR called. Total instances: " + instanceCount);
    }
    
    public void connect() {
        System.out.println("[" + instanceId + "] Connected to database");
    }
    
    public String getInstanceInfo() {
        return "Instance: " + instanceId;
    }
}