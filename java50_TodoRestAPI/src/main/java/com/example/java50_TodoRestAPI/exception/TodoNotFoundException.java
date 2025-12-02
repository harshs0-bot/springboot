package com.example.java50_TodoRestAPI.exception;

public class TodoNotFoundException  extends RuntimeException  {
    public TodoNotFoundException(String message){
        super(message);
    }
}
