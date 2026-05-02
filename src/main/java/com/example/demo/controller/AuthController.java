package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.JwtService;
import com.example.demo.util.EmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "https://turbo-succotash-gxq4v6g4g7pphv9jq-3000.app.github.dev", allowCredentials = "true")
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private EmailService emailService;

    // ---------------- REGISTER ----------------
    @PostMapping("/register")
    public Object register(@RequestBody User user) {

        User existing = userRepo.findByEmail(user.getEmail());

        if (existing != null) {
            return Map.of("message", "Already Registered");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);

        return Map.of("message", "User Registered Successfully");
    }

    // ---------------- LOGIN ----------------
    @PostMapping("/login")
    public Object login(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        User user = userRepo.findByEmail(email);

        if (user == null) {
            return Map.of("error", "User not found");
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return Map.of("error", "Invalid password");
        }

        String token = jwtService.generateToken(user.getId());

        return Map.of(
                "message", "Login successful",
                "token", token,
                "user", user
        );
    }

    // ---------------- GET USER ----------------
    @GetMapping("/user/{id}")
    public User getUser(@PathVariable String id) {
        return userRepo.findById(id).orElse(null);
    }

    // ---------------- FORGOT PASSWORD ----------------
    @PostMapping("/forgot")
    public Object forgotPassword(@RequestBody Map<String, String> body) {

        String email = body.get("email");

        User user = userRepo.findByEmail(email);

        if (user == null) {
            return Map.of("error", "Invalid Email");
        }

        String token = jwtService.generateResetToken(user.getId());

        String resetLink = "http://localhost:3000/reset/" + user.getId() + "/" + token;

        emailService.sendEmail(
                email,
                "Reset Password",
                "Click here to reset: " + resetLink
        );

        return Map.of("message", "Reset link sent");
    }

    // ---------------- RESET PASSWORD ----------------
    @PostMapping("/reset/{id}/{token}")
    public Object resetPassword(
            @PathVariable String id,
            @PathVariable String token,
            @RequestBody Map<String, String> body) {

        if (!jwtService.validateToken(token, id)) {
            return Map.of("error", "Invalid or expired token");
        }

        User user = userRepo.findById(id).orElse(null);

        if (user == null) {
            return Map.of("error", "User not found");
        }

        String newPassword = body.get("newPassword");

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepo.save(user);

        return Map.of("message", "Password reset successful");
    }
}