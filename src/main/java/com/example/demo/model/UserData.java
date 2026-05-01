package com.example.demo.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "UserData")
public class UserData {

    @Id
    private String id;   // this is USER ID (same as your Node _id)

    private List<Todo> todos;
    private List<Note> notes;
    private List<Task> tasks;
}