package com.rms.backend.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportsController {

    private final JdbcTemplate jdbcTemplate;

    public ReportsController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/summary")
    public Map<String,Object> summary(){

        Map<String,Object> data=new HashMap<>();

        Integer totalResources=jdbcTemplate.queryForObject(
        "SELECT COUNT(*) FROM resources",Integer.class);

        Integer allocated=jdbcTemplate.queryForObject(
        "SELECT COUNT(*) FROM resources WHERE status='ALLOCATED'",Integer.class);

        Integer available=jdbcTemplate.queryForObject(
        "SELECT COUNT(*) FROM resources WHERE status='AVAILABLE'",Integer.class);

        Integer requests=jdbcTemplate.queryForObject(
        "SELECT COUNT(*) FROM resource_requests WHERE status='PENDING'",Integer.class);

        data.put("totalResources",totalResources);
        data.put("allocated",allocated);
        data.put("available",available);
        data.put("pendingRequests",requests);

        return data;
    }
}