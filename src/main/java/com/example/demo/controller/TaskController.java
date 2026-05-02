package com.example.demo.controller;

// Spring annotations
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

// Java utilities
import java.util.List;
import java.util.Map;

// Your project classes
import com.example.demo.model.Task;
import com.example.demo.model.UserData;
import com.example.demo.service.UserDataService;

@RestController
@RequestMapping("/task")
@CrossOrigin(origins = "https://turbo-succotash-gxq4v6g4g7pphv9jq-3000.app.github.dev", allowCredentials = "true")
public class TaskController {

    @Autowired
    private UserDataService service;

    @GetMapping("/{userId}")
    public List<Task> getTasks(@PathVariable String userId) {
        return service.getTasks(userId);
    }

    @PostMapping("/{userId}")
    public UserData addTask(@PathVariable String userId, @RequestBody Task task) {
        return service.addTask(userId, task);
    }

    @PatchMapping("/{userId}/{taskId}")
    public UserData updateTask(
            @PathVariable String userId,
            @PathVariable String taskId,
            @RequestBody Map<String, Boolean> body) {

        return service.updateTask(userId, taskId, body.get("done"));
    }

    @DeleteMapping("/{userId}/{taskId}")
    public UserData deleteTask(
            @PathVariable String userId,
            @PathVariable String taskId) {

        return service.deleteTask(userId, taskId);
    }
}