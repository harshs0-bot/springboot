package com.example.java50_TodoRestAPI.service;

import com.example.java50_TodoRestAPI.entity.Todo;
import com.example.java50_TodoRestAPI.exception.TodoNotFoundException;
import com.example.java50_TodoRestAPI.repository.TodoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository repo;

    public TodoService(TodoRepository repo){
        this.repo=repo;
    }

    public List<Todo> getAllTodos(){
        return repo.findAll();
    }

    public Todo addTodo(Todo todo){
        return repo.save(todo);
    }

    public Todo updateTodo(Long id,Todo updatedTodo){
        Todo existing=repo.findById(id)
                .orElseThrow(()->new TodoNotFoundException("Todo not found:"+id));
        existing.setTitle(updatedTodo.getTitle());
        existing.setCompleted(updatedTodo.isCompleted());

        return repo.save(existing);
    }

    public void deleteTodo(Long id){
        if(!repo.existsById(id)) throw new TodoNotFoundException("Todo not found: "+id);
        repo.deleteById(id);
    }

}
