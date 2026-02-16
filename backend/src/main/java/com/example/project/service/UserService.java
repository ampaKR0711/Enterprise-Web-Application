
package com.example.project.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    public String authenticate(String username, String password) {
        return "JWT_TOKEN_GENERATED";
    }
}
