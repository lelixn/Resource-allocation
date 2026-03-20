package com.rms.backend.dao;

import com.rms.backend.model.Assignment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class AssignmentDao {

    private final JdbcTemplate jdbcTemplate;

    public AssignmentDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void assign(int userId, int resourceId) {
        String sql = "INSERT INTO assignments(user_id, resource_id, assigned_date) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, userId, resourceId, LocalDate.now());
    }

    public List<Assignment> findAll() {
        String sql = "SELECT * FROM assignments";
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Assignment(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getInt("resource_id"),
                        rs.getDate("assigned_date").toLocalDate()
                )
        );
    }
}