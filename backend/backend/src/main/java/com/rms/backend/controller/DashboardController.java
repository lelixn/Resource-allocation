package com.rms.backend.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rms.backend.dao.ResourceDao;
import com.rms.backend.dao.UserDao;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ResourceDao resourceDao;
    private final UserDao userDao;

    public DashboardController(ResourceDao resourceDao, UserDao userDao) {
        this.resourceDao = resourceDao;
        this.userDao = userDao;
    }

    @GetMapping("/stats")
    public Map<String, Integer> getStats() {

        int totalResources = resourceDao.countAll();
        int allocated = resourceDao.countByStatus("ALLOCATED");
        int available = resourceDao.countByStatus("AVAILABLE");
        int totalUsers = userDao.countAll();

        Map<String, Integer> stats = new HashMap<>();
        stats.put("totalResources", totalResources);
        stats.put("allocated", allocated);
        stats.put("available", available);
        stats.put("totalUsers", totalUsers);

        return stats;
    }
}