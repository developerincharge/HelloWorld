package com.rizvi.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.rizvi.service.UserService;
import com.rizvi.service.NotificationService;
import com.rizvi.service.OrderService;

@Component
public class AppRunner implements CommandLineRunner {

    @Autowired
    private ApplicationContext context;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== SPRING BEAN SCOPE DEMONSTRATION ===");
        System.out.println("Spring Application Context started.\n");

        System.out.println("=".repeat(60));
        System.out.println("TEST 1: SINGLETON BEAN BEHAVIOR");
        System.out.println("=".repeat(60));
        testSingletonBehavior();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST 2: PROTOTYPE BEAN BEHAVIOR");
        System.out.println("=".repeat(60));
        testPrototypeBehavior();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST 3: DEPENDENCY INJECTION BEHAVIOR");
        System.out.println("=".repeat(60));
        testDependencyInjectionBehavior();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TEST 4: MULTIPLE ORDER SERVICE INSTANCES");
        System.out.println("=".repeat(60));
        testMultipleOrderServices();

        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }

    private void testSingletonBehavior() {
        System.out.println("\n--- Getting UserService multiple times ---");

        UserService userService1 = context.getBean(UserService.class);
        UserService userService2 = context.getBean(UserService.class);
        UserService userService3 = context.getBean(UserService.class);

        System.out.println("\n--- Comparison Results ---");
        System.out.println("userService1 == userService2: " + (userService1 == userService2));
        System.out.println("userService2 == userService3: " + (userService2 == userService3));
        System.out.println("userService1 ID: " + userService1.getInstanceInfo());
        System.out.println("userService2 ID: " + userService2.getInstanceInfo());
        System.out.println("userService3 ID: " + userService3.getInstanceInfo());
    }

    private void testPrototypeBehavior() {
        System.out.println("\n--- Getting NotificationService multiple times ---");

        NotificationService notif1 = context.getBean(NotificationService.class);
        NotificationService notif2 = context.getBean(NotificationService.class);
        NotificationService notif3 = context.getBean(NotificationService.class);

        System.out.println("\n--- Comparison Results ---");
        System.out.println("notif1 == notif2: " + (notif1 == notif2));
        System.out.println("notif2 == notif3: " + (notif2 == notif3));
        System.out.println("notif1 ID: " + notif1.getInstanceInfo());
        System.out.println("notif2 ID: " + notif2.getInstanceInfo());
        System.out.println("notif3 ID: " + notif3.getInstanceInfo());
    }

    private void testDependencyInjectionBehavior() {
        System.out.println("\n--- Testing OrderService with injected dependencies ---");

        OrderService orderService = context.getBean(OrderService.class);
        orderService.processOrder("ORDER-001");

        System.out.println("\n--- Getting another OrderService ---");
        OrderService orderService2 = context.getBean(OrderService.class);
        orderService2.processOrder("ORDER-002");

        System.out.println("\n--- Analysis ---");
        System.out.println("OrderService is singleton, so same instance is reused");
        System.out.println("But it contains:");
        System.out.println("  - Singleton UserService (same instance always)");
        System.out.println("  - Prototype NotificationService (DIFFERENT instance injected at creation time)");
    }

    private void testMultipleOrderServices() {
        System.out.println("\n--- Creating multiple OrderService instances manually ---");

        OrderService order1 = context.getBean(OrderService.class);
        OrderService order2 = context.getBean(OrderService.class);

        System.out.println("order1 == order2: " + (order1 == order2));
        System.out.println("Same OrderService instance: " + (order1 == order2));
    }
}