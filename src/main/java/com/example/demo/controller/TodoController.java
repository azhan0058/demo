package com.example.demo.controller;

// Spring annotations
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

// Java utilities
import java.util.List;
import java.util.Map;

// Your project classes
import com.example.demo.model.Todo;
import com.example.demo.model.UserData;
import com.example.demo.service.UserDataService;

@RestController
@RequestMapping("/todo")
@CrossOrigin(origins = "https://turbo-succotash-gxq4v6g4g7pphv9jq-3000.app.github.dev", allowCredentials = "true")
public class TodoController {

    @Autowired
    private UserDataService service;

    @GetMapping("/{userId}")
    public List<Todo> getTodo(@PathVariable String userId) {
        return service.getTodos(userId);
    }

    @PostMapping("/{userId}")
    public UserData addTodo(@PathVariable String userId, @RequestBody Todo todo) {
        return service.addTodo(userId, todo);
    }

    @PatchMapping("/{userId}/{todoId}")
    public UserData updateTodo(
            @PathVariable String userId,
            @PathVariable String todoId,
            @RequestBody Map<String, Boolean> body) {

        return service.updateTodo(userId, todoId, body.get("status"));
    }

    @DeleteMapping("/{userId}/{todoId}")
    public UserData deleteTodo(
            @PathVariable String userId,
            @PathVariable String todoId) {

        return service.deleteTodo(userId, todoId);
    }
}