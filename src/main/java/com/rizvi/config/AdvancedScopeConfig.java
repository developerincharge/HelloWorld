package com.rizvi.config;

import com.rizvi.service.NotificationService;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.*;

//@Configuration
public class AdvancedScopeConfig {

    // Method injection for prototype in singleton
    @Bean
    @Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
    public OrderProcessor orderProcessor() {
        return new OrderProcessor() {
            // Use method injection to get fresh prototype instances
            @Override
            protected NotificationService createNotificationService() {
                return notificationService(); // Calls prototype method
            }
        };
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public NotificationService notificationService() {
        return new NotificationService();
    }

    // Lookup method injection (XML configuration alternative)
    public abstract static class OrderProcessor {
        public void process(String order) {
            NotificationService notifier = createNotificationService();
            notifier.sendNotification("Processing: " + order);
        }

        protected abstract NotificationService createNotificationService();
    }
}
