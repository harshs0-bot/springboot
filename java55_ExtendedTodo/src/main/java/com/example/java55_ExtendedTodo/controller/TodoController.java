package com.example.java55_ExtendedTodo.controller;

import com.example.java55_ExtendedTodo.entity.Todo;
import com.example.java55_ExtendedTodo.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) { this.service = service; }

    @GetMapping("/{id}")
    public Todo get(@PathVariable Long id) { return service.getById(id); }

    @GetMapping
    public List<Todo> myTodos(Authentication auth) {
        String username = auth.getName();
        return service.listByOwner(username);
    }

    @PostMapping
    public Todo create(@Valid @RequestBody Todo t, Authentication auth) {
        t.setOwner(auth.getName());
        return service.create(t);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @RequestBody Todo patch) {
        return service.update(id, patch);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
