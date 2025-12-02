package com.example.java54_Kafka.service;

import com.example.java54_Kafka.service.OrderProducer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {
    @KafkaListener(topics = "orders",groupId = "zomato-group")
    public void sendNotification(String message){
        System.out.println("Notification Received-> "+message);
    }
}
