package com.doto.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    @Autowired
    private TodoService service;

    // GET all todos
    @GetMapping
    public List<Todo> getTodos() {
        return service.getAllTodos();
    }

    // POST create todo
    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) {
        return service.saveTodo(todo);
    }
    @GetMapping("/{id}")
    public Todo getTodoById(@PathVariable Long id) {
        return service.getTodoById(id);
    }
    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo todo) {
        return service.updateTodo(id, todo);
    }
    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable Long id) {
       service.deleteTodo(id);
       return "Todo Deleted Successfully!";
    }
}
