package com.example.java50_TodoRestAPI.controller;

import com.example.java50_TodoRestAPI.entity.Todo;
import com.example.java50_TodoRestAPI.service.TodoService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/todos")
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service){
        this.service=service;
    }

    @GetMapping
    public List<Todo> getAll(){
        return service.getAllTodos();
    }

    @PostMapping
    public Todo create(@Valid @RequestBody Todo todo){
        return service.addTodo(todo);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id,@Valid @RequestBody Todo todo){
        return service.updateTodo(id,todo);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteTodo(id);
    }


}
