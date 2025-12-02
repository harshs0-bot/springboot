package com.example.Java46_spring_ioc_demo;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowire;

@Component
public class Car {
    private final Engine engine;
    public Car(Engine engine) {
        this.engine = engine;
    }
    public void drive() {
        engine.start();
        System.out.println("🚗 Car is driving!");
    }
}
