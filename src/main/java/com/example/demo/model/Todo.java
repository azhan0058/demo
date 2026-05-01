package com.example.demo.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
    private String todoId;
    private String title;
    private boolean status;
}