package com.rms.backend.controller;

import com.rms.backend.service.UserService;
import com.rms.backend.model.User;
import com.rms.backend.security.JwtUtil;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public void register(@RequestBody Map<String,String> body){

    String username = body.get("username");
    String password = body.get("password");

    userService.register(username, password);

    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        boolean success = userService.login(user.getUsername(), user.getPassword());

        if (success) {
            User dbUser = userService.getByUsername(user.getUsername());
            return jwtUtil.generateToken(dbUser.getUsername(), dbUser.getRole());
        } else {
            return "Invalid credentials!";
        }
    }
}