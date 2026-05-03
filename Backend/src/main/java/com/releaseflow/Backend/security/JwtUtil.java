package com.releaseflow.Backend.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")         // Reads from application.properties
    private String secret;

    @Value("${jwt.expiration}")     // Reads from application.properties
    private long expiration;

    // Convert secret string to a secure key
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // Generate token when user logs in
    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)                                    // Store email in token
                .issuedAt(new Date())                              // When token was created
                .expiration(new Date(System.currentTimeMillis() + expiration))  // Expiry
                .signWith(getSigningKey())                         // Sign with secret key
                .compact();                                        // Build the token string
    }

    // Extract email from token
    public String extractEmail(String token) {
        return extractClaims(token).getSubject();
    }

    // Check if token is still valid
    public boolean isTokenValid(String token) {
        try {
            extractClaims(token);   // If this doesn't throw exception, token is valid
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Extract all information from token
    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())     // Verify signature
                .build()
                .parseSignedClaims(token)        // Parse the token
                .getPayload();                   // Get the data inside
    }
}