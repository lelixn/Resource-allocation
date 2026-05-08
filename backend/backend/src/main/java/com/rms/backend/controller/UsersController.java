package com.rms.backend.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rms.backend.dao.AllocationDao;
import com.rms.backend.dao.UserDao;
import com.rms.backend.model.Allocation;
import com.rms.backend.model.User;

@RestController
@RequestMapping("/api/users")
public class UsersController {

    @Autowired
    private UserDao userDao;

    @Autowired
    private AllocationDao allocationDao;

    @GetMapping
    public List<Map<String, Object>> getAllUsers() {
        System.out.println(">>> [UsersController] /api/users called! Fetching all users...");
        List<User> users = userDao.findAll();
        List<Allocation> allAllocations = allocationDao.findAll();

        System.out.println(">>> [UsersController] Found " + users.size() + " users in DB.");

        return users.stream().map(user -> {
            String uName = user.getUsername();
            List<Allocation> userAllocs = allAllocations.stream()
                .filter(a -> a.getUsername() != null && a.getUsername().equals(uName) && "ACTIVE".equals(a.getStatus()))
                .collect(Collectors.toList());

            java.util.Map<String, Object> map = new java.util.HashMap<>();
            map.put("id", user.getId());
            map.put("username", uName != null ? uName : "Unknown");
            map.put("role", user.getRole() != null ? user.getRole() : "EMPLOYEE");
            map.put("status", "ACTIVE");
            map.put("allocations", userAllocs);
            return map;
        }).collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable int id) {
        userDao.deleteById(id);
    }

    @PutMapping("/role")
    public void updateRole(@RequestBody Map<String, Object> body) {
        int id = Integer.parseInt(body.get("id").toString());
        String role = (String) body.get("role");
        userDao.updateRole(id, role);
    }

    @PutMapping("/profile")
    public void updateProfile(@RequestBody Map<String, Object> body) {
        String username = (String) body.get("username");
        String email = (String) body.get("email");
        boolean emailNotifications = Boolean.parseBoolean(body.get("emailNotifications").toString());
        
        User user = userDao.findByUsername(username);
        if (user != null) {
            userDao.updateProfile(user.getId(), email, emailNotifications);
        }
    }

    @GetMapping("/profile")
    public User getProfile(@RequestParam String username) {
        return userDao.findByUsername(username);
    }
}
