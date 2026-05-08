package com.rms.backend.dao;

import com.rms.backend.model.Resource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ResourceDao {

    private final JdbcTemplate jdbcTemplate;

    public ResourceDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Resource resource) {
        String sql = "INSERT INTO resources(name, type, status) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, resource.getName(), resource.getType(), resource.getStatus());
    }

    public List<Resource> findAll() {
        String sql = "SELECT * FROM resources";
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Resource(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("status")
                )
        );
    }
    
    public int countAll() {
        String sql = "SELECT COUNT(*) FROM resources";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    public int countByStatus(String status) {
        String sql = "SELECT COUNT(*) FROM resources WHERE status = ?";
        return jdbcTemplate.queryForObject(sql, Integer.class, status);
    }
    

    public void updateStatus(int id, String status) {
        String sql = "UPDATE resources SET status = ? WHERE id = ?";
        jdbcTemplate.update(sql, status, id);
    }
    
    public void update(int id, String name, String type) {
        String sql = "UPDATE resources SET name=?, type=? WHERE id=?";
        jdbcTemplate.update(sql, name, type, id);
    }
    
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM resources WHERE id = ?", id);
    }
    public int countActiveAllocations() {
        String sql = "SELECT COUNT(*) FROM allocations WHERE status = 'ACTIVE'";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

}