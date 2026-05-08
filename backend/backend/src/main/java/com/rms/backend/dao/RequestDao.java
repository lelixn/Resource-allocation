package com.rms.backend.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.rms.backend.model.Request;

@Repository
public class RequestDao {

    private final JdbcTemplate jdbcTemplate;

    public RequestDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void create(int resourceId, String username) {
        String sql = "INSERT INTO requests(resource_id, username, status) VALUES (?, ?, 'PENDING')";
        jdbcTemplate.update(sql, resourceId, username);
    }

    public List<Request> getAll() {
        return jdbcTemplate.query(
            "SELECT req.*, res.name AS resource_name, res.type AS resource_type " +
            "FROM requests req LEFT JOIN resources res ON req.resource_id = res.id",
            (rs, rowNum) -> {
                Request r = new Request();
                r.setId(rs.getInt("id"));
                r.setResourceId(rs.getInt("resource_id"));
                r.setResourceName(rs.getString("resource_name"));
                r.setResourceType(rs.getString("resource_type"));
                r.setUsername(rs.getString("username"));
                r.setStatus(rs.getString("status"));
                return r;
            }
        );
    }

    public void updateStatus(int id, String status) {
        jdbcTemplate.update(
            "UPDATE requests SET status=? WHERE id=?",
            status, id
        );
    }
}