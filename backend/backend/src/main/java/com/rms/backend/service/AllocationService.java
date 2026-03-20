package com.rms.backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.rms.backend.dao.AllocationDao;
import com.rms.backend.dao.ResourceDao;
import com.rms.backend.model.Allocation;

@Service
public class AllocationService {

    @Autowired
    private AllocationDao allocationDao;

    @Autowired
    private ResourceDao resourceDao;

    public void allocateResource(int resourceId, String username) {

        Allocation allocation = new Allocation();
        allocation.setResourceId(resourceId);
        allocation.setUsername(username);
        allocation.setAllocatedDate(LocalDateTime.now());

        allocationDao.allocate(allocation);

        resourceDao.updateStatus(resourceId, "ALLOCATED");
    }
    
    public void returnResource(int resourceId) {

        allocationDao.completeAllocation(resourceId);
        resourceDao.updateStatus(resourceId, "AVAILABLE");
    }
    
    @GetMapping("/allocations")
    public List<Allocation> getAllAllocations() {
        return allocationDao.findAll();
    }

	public void release(int id) {
		// TODO Auto-generated method stub
		
	}
}
