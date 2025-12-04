package com.example.todos.service;

import com.example.todos.model.Todo;
import com.example.todos.repository.TodoFileRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoFileRepository repository;

    public TodoService(TodoFileRepository repository) {
        this.repository = repository;
    }

    public List<Todo> getAll(){
        return repository.getAll();
    }

    public Todo getById(long id){
        return repository.getById(id);
    }

    public Todo create(String title){
        return repository.add(title);
    }

    public Todo update(long id, String title, boolean done){
        return repository.update(id, title, done);
    }

    public void delete(long id){
        repository.delete(id);
    }

}
