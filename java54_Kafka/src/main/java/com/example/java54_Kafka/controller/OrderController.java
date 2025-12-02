package com.example.java54_Kafka.controller;

import com.example.java54_Kafka.service.OrderProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {
    private final OrderProducer producer;

    public OrderController(OrderProducer producer){
        this.producer=producer;
    }

    @PostMapping
    public String placeOrder(@RequestBody String order){
        producer.placeOrder(order);
        return "order request received"+ order;
    }
}
