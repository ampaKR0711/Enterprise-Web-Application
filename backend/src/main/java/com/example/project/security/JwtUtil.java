
package com.example.project.security;

public class JwtUtil {
    public String generateToken(String username) {
        return "dummy-jwt-token-for-" + username;
    }
}
