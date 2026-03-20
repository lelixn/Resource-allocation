package com.rms.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/my-resources")
public class MyResourcesController {

    private final JdbcTemplate jdbcTemplate;

    public MyResourcesController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/{userId}")
    public List<Map<String,Object>> getUserResources(@PathVariable int userId){

        return jdbcTemplate.queryForList(
        """
        SELECT a.id,
               r.name,
               r.type,
               a.allocated_at
        FROM allocations a
        JOIN resources r ON r.id=a.resource_id
        WHERE a.user_id=? AND a.returned_at IS NULL
        """,
        userId);

    }
}
