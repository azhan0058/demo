package com.example.demo.service;

// JWT library
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.Keys;

// Spring annotations
import org.springframework.stereotype.Service;

// Java utilities
import java.util.Date;

@Service
public class JwtService {

    private final String SECRET = "your_super_secret_key_that_is_at_least_32_characters_long"; // Should ideally be a more secure secret
 
    private java.security.Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // Method to generate the token
    public String generateToken(String userId) {
        return Jwts.builder()
                .setSubject(userId) // Set the userId as the subject of the token
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // Token validity for 1 day
                .signWith(getSigningKey()) // Use the correct signing method with HMAC
                .compact();
    }

    // Method to generate reset token (same as regular token)
    public String generateResetToken(String userId) {
        return generateToken(userId);
    }

    // Method to validate the token
    public boolean validateToken(String token, String userId) {
        try {
            String id = Jwts.parserBuilder()
                    .setSigningKey(getSigningKey()) // Use correct signing key
                    .build()
                    .parseClaimsJws(token) // Parse the token and get the claims
                    .getBody()
                    .getSubject(); // Get the user ID (subject) from the claims

            return id.equals(userId); // Check if the token is valid for the given user ID
        } catch (JwtException e) {
            return false; // If there's any error in token validation, return false
        }
    }

    // Method to extract the user ID from the token
    public String extractUserId(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(getSigningKey()) // Use correct signing key
                    .build()
                    .parseClaimsJws(token) // Parse the token into Claims
                    .getBody(); // Get the claims body

            return claims.getSubject(); // Return the user ID (subject) from the claims
        } catch (JwtException e) {
            // If parsing fails, you can log or handle the exception as needed
            throw new RuntimeException("Failed to extract user ID from token");
        }
    }
}