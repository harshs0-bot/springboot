package com.example.java54_Kafka.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaAdmin;

@Service
public class OrderProducer {
    private final KafkaTemplate<String,String> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void placeOrder(String orderDetails) {
        kafkaTemplate.send("orders", orderDetails);
        System.out.println("🟢 Order Sent → " + orderDetails);
    }
}
