package com.example.todos.controller;

import com.example.todos.dto.TodoDTO;
import com.example.todos.logging.CustomLogging;
import com.example.todos.model.Todo;
import com.example.todos.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service){
        this.service = service;
    }

    @CustomLogging
    @GetMapping
    public List<Todo> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Todo getById(@PathVariable long id){
        return service.getById(id);
    }

    @CustomLogging
    @PostMapping
    public Todo create(@RequestBody TodoDTO dto){
        return service.create(dto.getTitle());
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable long id, @RequestBody TodoDTO dto){
        return service.update(id, dto.getTitle(), dto.isDone());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id){
        service.delete(id);
    }


}
