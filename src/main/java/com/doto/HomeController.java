package com.doto.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private TodoService service;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("todos", service.getAllTodos());
        return "index";
    }

    @GetMapping("/add")
    public String addTodo(Model model) {
        model.addAttribute("todo", new Todo());
        return "add";
    }

    @PostMapping("/save")
    public String saveTodo(@ModelAttribute Todo todo) {
        service.saveTodo(todo);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        service.deleteTodo(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editTodo(@PathVariable Long id, Model model) {
        model.addAttribute("todo", service.getTodoById(id));
        return "edit";
    }

    @PostMapping("/update")
    public String updateTodo(@ModelAttribute Todo todo) {
        service.saveTodo(todo);
        return "redirect:/";
    }
}