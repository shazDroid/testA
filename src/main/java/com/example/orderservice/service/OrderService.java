package com.example.orderservice.service;

import com.example.orderservice.model.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public Order getOrderById(String orderId) {
        // Simulate fetching order
        return new Order(orderId, "customer-123", 99.99, "PENDING");
    }

    public Order createOrder(Order order) {
        // Simulate order creation
        order.setStatus("CREATED");
        
        // Emit Kafka event
        String eventMessage = String.format("{\"orderId\":\"%s\",\"customerId\":\"%s\",\"amount\":%.2f,\"status\":\"%s\"}",
                order.getOrderId(), order.getCustomerId(), order.getAmount(), order.getStatus());
        kafkaTemplate.send("order.created", order.getOrderId(), eventMessage);
        
        return order;
    }
}
