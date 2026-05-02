package com.example.demo.controller;

// Spring annotations
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

// Java utilities
import java.util.List;
import java.util.Map;

// Your project classes
import com.example.demo.model.Note;
import com.example.demo.model.UserData;
import com.example.demo.service.UserDataService;

@RestController
@RequestMapping("/note")
@CrossOrigin(origins = "https://turbo-succotash-gxq4v6g4g7pphv9jq-3000.app.github.dev", allowCredentials = "true")
public class NoteController {

    @Autowired
    private UserDataService service;

    @GetMapping("/{userId}")
    public List<Note> getNotes(@PathVariable String userId) {
        return service.getNotes(userId);
    }

    @PostMapping("/{userId}")
    public UserData addNote(@PathVariable String userId, @RequestBody Note note) {
        return service.addNote(userId, note);
    }

    @PatchMapping("/{userId}/{noteId}")
    public UserData updateNote(
            @PathVariable String userId,
            @PathVariable String noteId,
            @RequestBody Map<String, String> body) {

        return service.updateNote(userId, noteId, body.get("newText"));
    }

    @DeleteMapping("/{userId}/{noteId}")
    public UserData deleteNote(
            @PathVariable String userId,
            @PathVariable String noteId) {

        return service.deleteNote(userId, noteId);
    }
}