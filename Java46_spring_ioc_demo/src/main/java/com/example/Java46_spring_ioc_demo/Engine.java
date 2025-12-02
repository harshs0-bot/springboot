package com.example.Java46_spring_ioc_demo;
import org.springframework.stereotype.Component;

@Component
public class Engine {
    public void start(){
        System.out.println("Engine started!");
    }
}
