
package com.example.project.controller;

import org.springframework.web.bind.annotation.*;
import com.example.project.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        return userService.authenticate(username, password);
    }

    @GetMapping("/test")
    public String test() {
        return "Secure API Working";
    }
}
