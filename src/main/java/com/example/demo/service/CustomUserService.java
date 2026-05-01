package com.example.demo.service;

// Spring annotations
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

// Spring Security
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

// Java utilities
import java.util.ArrayList;

// Your project classes
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;


@Service
public class CustomUserService implements UserDetailsService {

    @Autowired
    private UserRepository repo;

    @Override
    public UserDetails loadUserByUsername(String email) {

        User user = repo.findByEmail(email);

        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            new ArrayList<>()
        );
    }
}