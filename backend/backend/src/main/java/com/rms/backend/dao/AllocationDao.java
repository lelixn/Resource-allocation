package com.rms.backend.dao;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.rms.backend.model.Allocation;

@Repository
public class AllocationDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void allocate(Allocation allocation) {

        String sql = "INSERT INTO allocations(resource_id, username, allocated_date, status) VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(sql,
                allocation.getResourceId(),
                allocation.getUsername(),
                allocation.getAllocatedDate(),
                "ACTIVE");
    }

    public void completeAllocation(int resourceId) {

        String sql = "UPDATE allocations SET status = 'COMPLETED', return_date = NOW() WHERE resource_id = ? AND status = 'ACTIVE'";

        jdbcTemplate.update(sql, resourceId);
    }

    public List<Allocation> findAll() {

        String sql = "SELECT * FROM allocations";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Allocation a = new Allocation();
            a.setId(rs.getInt("id"));
            a.setResourceId(rs.getInt("resource_id"));
            a.setUsername(rs.getString("username"));
            a.setAllocatedDate(rs.getTimestamp("allocated_date").toLocalDateTime());

            Timestamp returnDate = rs.getTimestamp("return_date");
            if (returnDate != null) {
                a.setReturnDate(returnDate.toLocalDateTime());
            }

            a.setStatus(rs.getString("status"));

            return a;
        });
    }

    public void releaseById(int id) {
        String sql = "SELECT resource_id FROM allocations WHERE id = ? AND status = 'ACTIVE'";
        List<Integer> ids = jdbcTemplate.queryForList(sql, Integer.class, id);

        if (!ids.isEmpty()) {
            int resourceId = ids.get(0);
            String updateAlloc = "UPDATE allocations SET status = 'COMPLETED', return_date = NOW() WHERE id = ?";
            jdbcTemplate.update(updateAlloc, id);

            String updateRes = "UPDATE resources SET status = 'AVAILABLE' WHERE id = ?";
            jdbcTemplate.update(updateRes, resourceId);
        }
    }

    public List<Allocation> findActiveByUsername(String username) {
        String sql = "SELECT a.id, a.resource_id, a.username, a.allocated_date, a.return_date, a.status, " +
                "r.name AS resource_name, r.type AS resource_type " +
                "FROM allocations a " +
                "JOIN resources r ON a.resource_id = r.id " +
                "WHERE a.username = ? AND a.status = 'ACTIVE'";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Allocation a = new Allocation();
            a.setId(rs.getInt("id"));
            a.setResourceId(rs.getInt("resource_id"));
            a.setUsername(rs.getString("username"));
            a.setAllocatedDate(rs.getTimestamp("allocated_date").toLocalDateTime());

            Timestamp returnDate = rs.getTimestamp("return_date");
            if (returnDate != null) {
                a.setReturnDate(returnDate.toLocalDateTime());
            }

            a.setStatus(rs.getString("status"));
            a.setResourceName(rs.getString("resource_name"));
            a.setResourceType(rs.getString("resource_type"));

            return a;
        }, username);
    }

}