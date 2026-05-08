package com.rms.backend.dao;

import com.rms.backend.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao {

    private final JdbcTemplate jdbcTemplate;

    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username=?";
        return jdbcTemplate.queryForObject(
                sql,
                new Object[] { username },
                (rs, rowNum) -> new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("email"),
                        rs.getBoolean("email_notifications")));
    }

    public void save(User user) {
        String sql = "INSERT INTO users(username, password, role) VALUES(?,?,?)";
        jdbcTemplate.update(sql, user.getUsername(), user.getPassword(), user.getRole());
    }

    public int countAll() {
        String sql = "SELECT COUNT(*) FROM users";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    public java.util.List<User> findAll() {
        return jdbcTemplate.query("SELECT * FROM users", (rs, rowNum) -> new User(
                rs.getInt("id"),
                rs.getString("username"),
                null,
                rs.getString("role"),
                rs.getString("email"),
                rs.getBoolean("email_notifications")));
    }

    public void deleteById(int id) {
        jdbcTemplate.update("DELETE FROM users WHERE id=?", id);
    }

    public void updateRole(int id, String role) {
        jdbcTemplate.update("UPDATE users SET role=? WHERE id=?", role, id);
    }

    public void updateProfile(int id, String email, boolean emailNotifications) {
        String sql = "UPDATE users SET email=?, email_notifications=? WHERE id=?";
        jdbcTemplate.update(sql, email, emailNotifications, id);
    }
}