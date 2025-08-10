package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication // Enables component scanning & auto-configuration
public class Main {
    public static void main(String[] args) {
        ApplicationContext context= SpringApplication.run(Main.class, args);
        var orderService= context.getBean(OrderService.class);
       // var orderservice=new OrderService();
        orderService.placeOrder();
    }
}
