package com.rms.backend.dao;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RequestDao {

    private final JdbcTemplate jdbcTemplate;

    public RequestDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void create(int userId, String type, String reason) {

        jdbcTemplate.update(
            "INSERT INTO resource_requests(user_id,resource_type,reason) VALUES (?,?,?)",
            userId,
            type,
            reason
        );
    }

    public List<Map<String,Object>> getAll() {

        return jdbcTemplate.queryForList(
            """
            SELECT r.id,
                   u.username,
                   r.resource_type,
                   r.reason,
                   r.status,
                   r.requested_at
            FROM resource_requests r
            JOIN users u ON u.id=r.user_id
            ORDER BY r.requested_at DESC
            """
        );
    }

    public void approve(int id,int adminId){

        jdbcTemplate.update(
            "UPDATE resource_requests SET status='APPROVED',approved_by=? WHERE id=?",
            adminId,
            id
        );
    }

    public void reject(int id){

        jdbcTemplate.update(
            "UPDATE resource_requests SET status='REJECTED' WHERE id=?",
            id
        );
    }
}
