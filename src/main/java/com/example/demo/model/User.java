package com.example.demo.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "Authentication")
public class User {

    @Id
    private String id;

    private String userName;
    private String email;
    private String password;

    private String googleId;
    private String fbId;

    private String picUrl = "https://static.thenounproject.com/png/4851855-200.png";
}