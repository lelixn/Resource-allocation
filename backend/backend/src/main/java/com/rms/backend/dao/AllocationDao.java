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
                "ACTIVE"
        );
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

	
   
}