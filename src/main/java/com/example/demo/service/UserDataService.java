package com.example.demo.service;

// Spring annotations
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

// Java utilities
import java.util.List;

// Your project classes
import com.example.demo.model.UserData;
import com.example.demo.model.Todo;
import com.example.demo.model.Note;
import com.example.demo.model.Task;
import com.example.demo.repository.UserDataRepository;

@Service
public class UserDataService {

    @Autowired
    private UserDataRepository repo;

    // ---------- GET OR CREATE USER DATA ----------
    public UserData getOrCreate(String userId) {
        return repo.findById(userId)
                .orElseGet(() -> {
                    UserData user = new UserData();
                    user.setId(userId);
                    return repo.save(user);
                });
    }

    // ---------- TODO ----------
    public List<Todo> getTodos(String userId) {
        return getOrCreate(userId).getTodos();
    }

    public UserData addTodo(String userId, Todo todo) {
        UserData user = getOrCreate(userId);
        user.getTodos().add(todo);
        return repo.save(user);
    }

    public UserData updateTodo(String userId, String todoId, boolean status) {
        UserData user = getOrCreate(userId);

        user.getTodos().forEach(t -> {
            if (t.getTodoId().equals(todoId)) {
                t.setStatus(status);
            }
        });

        return repo.save(user);
    }

    public UserData deleteTodo(String userId, String todoId) {
        UserData user = getOrCreate(userId);
        user.getTodos().removeIf(t -> t.getTodoId().equals(todoId));
        return repo.save(user);
    }

    // ---------- NOTE ----------
    public List<Note> getNotes(String userId) {
        return getOrCreate(userId).getNotes();
    }

    public UserData addNote(String userId, Note note) {
        UserData user = getOrCreate(userId);
        user.getNotes().add(note);
        return repo.save(user);
    }

    public UserData updateNote(String userId, String noteId, String text) {
        UserData user = getOrCreate(userId);

        user.getNotes().forEach(n -> {
            if (n.getId().equals(noteId)) {
                n.setNoteText(text);
            }
        });

        return repo.save(user);
    }

    public UserData deleteNote(String userId, String noteId) {
        UserData user = getOrCreate(userId);
        user.getNotes().removeIf(n -> n.getId().equals(noteId));
        return repo.save(user);
    }

    // ---------- TASK ----------
    public List<Task> getTasks(String userId) {
        return getOrCreate(userId).getTasks();
    }

    public UserData addTask(String userId, Task task) {
        UserData user = getOrCreate(userId);
        user.getTasks().add(task);
        return repo.save(user);
    }

    public UserData updateTask(String userId, String taskId, boolean done) {
        UserData user = getOrCreate(userId);

        user.getTasks().forEach(t -> {
            if (t.getId().equals(taskId)) {
                t.setDone(done);
            }
        });

        return repo.save(user);
    }

    public UserData deleteTask(String userId, String taskId) {
        UserData user = getOrCreate(userId);
        user.getTasks().removeIf(t -> t.getId().equals(taskId));
        return repo.save(user);
    }
}