package com.rms.backend.controller;

import com.rms.backend.service.UserService;
import com.rms.backend.model.User;
import com.rms.backend.security.JwtUtil;

import java.util.Map;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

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

    @PostMapping("/google")
    public ResponseEntity<?> googleLogin(@RequestBody Map<String, String> body) {
        String token = body.get("token");
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "https://oauth2.googleapis.com/tokeninfo?id_token=" + token;
            Map<String, Object> payload = restTemplate.getForObject(url, Map.class);
            
            if (payload == null || !payload.containsKey("email")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Google Token");
            }
            
            String email = (String) payload.get("email");
            
            User user = userService.getByUsername(email);
            if (user == null) {
                userService.register(email, UUID.randomUUID().toString());
                user = userService.getByUsername(email);
            }
            
            String jwt = jwtUtil.generateToken(user.getUsername(), user.getRole());
            return ResponseEntity.ok(jwt);
            
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Google Authentication Failed");
        }
    }
}