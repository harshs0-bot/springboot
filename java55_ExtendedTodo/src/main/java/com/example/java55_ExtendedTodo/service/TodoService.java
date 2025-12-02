package com.example.java55_ExtendedTodo.service;

import com.example.java55_ExtendedTodo.entity.Todo;
import com.example.java55_ExtendedTodo.repository.TodoRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository repo;
    private final AsyncNotifier notifier;

    public TodoService(TodoRepository repo, AsyncNotifier notifier) {
        this.repo = repo; this.notifier = notifier;
    }

    @Cacheable(value = "todo", key = "#id")
    public Todo getById(Long id) {
        System.out.println("DB hit → getById " + id);
        return repo.findById(id).orElse(null);
    }

    @Cacheable(value = "todo_owner", key = "#owner")
    public List<Todo> listByOwner(String owner) {
        System.out.println("DB hit → listByOwner " + owner);
        return repo.findByOwner(owner);
    }

    @CachePut(value = "todo", key = "#result.id")
    public Todo create(Todo t) {
        var saved = repo.save(t);
        notifier.onTodoCreated(t.getOwner(), t.getTitle()); // async
        // also refresh owner list cache
        evictOwnerList(t.getOwner());
        return saved;
    }

    @CachePut(value = "todo", key = "#id")
    public Todo update(Long id, Todo patch) {
        var t = repo.findById(id).orElseThrow();
        t.setTitle(patch.getTitle() != null ? patch.getTitle() : t.getTitle());
        t.setCompleted(patch.isCompleted());
        var saved = repo.save(t);
        evictOwnerList(t.getOwner());
        return saved;
    }

    @CacheEvict(value = "todo", key = "#id")
    public void delete(Long id) {
        var t = repo.findById(id).orElse(null);
        repo.deleteById(id);
        if (t != null) evictOwnerList(t.getOwner());
    }

    @CacheEvict(value = "todo_owner", key = "#owner")
    public void evictOwnerList(String owner) { /* no-op */ }
}

