package com.rms.backend.dao;

import com.rms.backend.model.ActivityLog;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ActivityLogDao {

    private final JdbcTemplate jdbcTemplate;

    public ActivityLogDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        init();
    }

    private void init() {
        String sql = "CREATE TABLE IF NOT EXISTS activity_logs (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "action_type VARCHAR(50), " +
                "username VARCHAR(100), " +
                "resource_name VARCHAR(100), " +
                "details TEXT, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        jdbcTemplate.execute(sql);
    }

    public void log(String actionType, String username, String resourceName, String details) {
        String sql = "INSERT INTO activity_logs (action_type, username, resource_name, details) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, actionType, username, resourceName, details);
    }

    public List<ActivityLog> getAll() {
        String sql = "SELECT * FROM activity_logs ORDER BY created_at DESC LIMIT 50";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            ActivityLog log = new ActivityLog();
            log.setId(rs.getInt("id"));
            log.setActionType(rs.getString("action_type"));
            log.setUsername(rs.getString("username"));
            log.setResourceName(rs.getString("resource_name"));
            log.setDetails(rs.getString("details"));
            log.setCreatedAt(rs.getObject("created_at"));
            return log;
        });
    }
}
