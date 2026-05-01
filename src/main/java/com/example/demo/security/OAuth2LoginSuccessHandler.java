package com.example.demo.security;

import org.springframework.beans.factory.annotation.Value;
// Spring annotations
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

// Spring Security
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.oauth2.core.user.OAuth2User;

// Servlet
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Java
import java.io.IOException;

// Your project classes
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {



    @Autowired
    private UserRepository repo;

    @Value("${frontend.url}")
     private String frontendUrl;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        OAuth2User user = (OAuth2User) authentication.getPrincipal();

        String email = user.getAttribute("email");
        String name = user.getAttribute("name");

        User existingUser = repo.findByEmail(email);

        if (existingUser == null) {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setUserName(name);
            repo.save(newUser);
        }

        response.sendRedirect(frontendUrl + "/home");
    }
}