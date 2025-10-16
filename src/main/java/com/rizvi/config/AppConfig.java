package com.rizvi.config;


import com.rizvi.service.NotificationService;
import com.rizvi.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;


//@Configuration
public class AppConfig {

    // Singleton bean (default scope)
    @Bean
    // @Scope("singleton") is optional as it's the default
    public UserService userService() {
        return new UserService();
    }

    // Prototype bean
    @Bean
    @Scope("prototype")
    public NotificationService notificationService() {
        return new NotificationService();
    }
}
