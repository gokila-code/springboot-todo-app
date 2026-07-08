package com.doto.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository repository;

    public List<Todo> getAllTodos() {
        return repository.findAll();
    }

    public Todo saveTodo(Todo todo) {
    return repository.save(todo);
    }

    public Todo getTodoById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteTodo(Long id) {
        repository.deleteById(id);
    }
    public Todo updateTodo(Long id, Todo updatedTodo) {
      Todo todo = repository.findById(id).orElseThrow();

      todo.setTitle(updatedTodo.getTitle());
      todo.setDescription(updatedTodo.getDescription());
      todo.setCompleted(updatedTodo.getCompleted());

      return repository.save(todo);
    }
}