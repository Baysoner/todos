package com.example.todos.repository;

import com.example.todos.model.Todo;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TodoFileRepository {
    private final File file = new File("todos.json");
    private final ObjectMapper mapper = new ObjectMapper();

    private List<Todo> todos = new ArrayList<>();
    private long nextId = 1;

    public TodoFileRepository() {
        loadFromFile();
    }

    public List<Todo> getAll() {
        return new ArrayList<>(todos);
    }

    public Todo getById(long id) {
        for(Todo todo : todos) {
            if(todo.getId() == id) {
                return todo;
            }
        }
        throw new IllegalArgumentException("Todo with id " + id + " not found");
    }

    public Todo add(String title) {
        Todo todo = new Todo();
        todo.setId(nextId++);
        todo.setTitle(title);
        todo.setDone(false);

        todos.add(todo);
        saveToFile();
        return todo;
    }

    public Todo update(long id, String title, boolean done){
        Todo todo = getById(id);
        todo.setTitle(title);
        todo.setDone(done);
        saveToFile();
        return todo;
    }

    public void delete(long id) {
        Todo toRemove = null;
        for (Todo todo : todos) {
            if (todo.getId() == id) {
                toRemove = todo;
                break;
            }
        }
        if (toRemove != null) {
            todos.remove(toRemove);
            saveToFile();
        } else {
            throw new IllegalArgumentException("Todo not found: " + id);
        }
    }

    private void loadFromFile() {
        if (!file.exists() || file.length() == 0) {
            todos = new ArrayList<>();
            nextId = 1;
            return;
        }
        todos = mapper.readValue(file, new TypeReference<List<Todo>>() {});
        long maxId = 0;
        for (Todo todo : todos) {
            if (todo.getId() > maxId) {
                maxId = todo.getId();
            }
        }
        nextId = maxId + 1;
    }

    private void saveToFile() {
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, todos);
    }

}
