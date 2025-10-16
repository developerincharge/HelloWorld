package com.rizvi;

import com.rizvi.service.NotificationService;
import com.rizvi.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import com.rizvi.service.UserService;
import com.rizvi.service.NotificationService;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class BeanScopeTest {

    @Autowired
    private ApplicationContext context;

    @Test
    public void testSingletonScope() {
        UserService userService1 = context.getBean(UserService.class);
        UserService userService2 = context.getBean(UserService.class);
        
        assertSame(userService1, userService2, "Singleton beans should be the same instance");
    }

    @Test
    public void testPrototypeScope() {
        NotificationService notif1 = context.getBean(NotificationService.class);
        NotificationService notif2 = context.getBean(NotificationService.class);
        
        assertNotSame(notif1, notif2, "Prototype beans should be different instances");
    }
}