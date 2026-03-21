package com.rms.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activity")
public class ActivityController {

    private final JdbcTemplate jdbcTemplate;

    public ActivityController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public List<Map<String, Object>> getActivity() {

        return jdbcTemplate.queryForList(
                """
                        SELECT r.name AS resource,
                               u.username AS user,
                               a.allocated_at,
                               a.returned_at
                        FROM allocations a
                        JOIN resources r ON r.id=a.resource_id
                        JOIN users u ON u.id=a.user_id
                        ORDER BY a.allocated_at DESC
                        """);

    }
}
