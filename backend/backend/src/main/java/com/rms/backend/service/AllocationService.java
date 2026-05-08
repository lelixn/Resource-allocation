package com.rms.backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.rms.backend.dao.AllocationDao;
import com.rms.backend.dao.ResourceDao;
import com.rms.backend.dao.ActivityLogDao;
import com.rms.backend.model.Allocation;

@Service
public class AllocationService {

    @Autowired
    private AllocationDao allocationDao;

    @Autowired
    private ResourceDao resourceDao;

    @Autowired
    private ActivityLogDao logDao;

    @Autowired
    private com.rms.backend.dao.UserDao userDao;

    @Autowired
    private EmailService emailService;

    public void allocateResource(int resourceId, String username) {

        Allocation allocation = new Allocation();
        allocation.setResourceId(resourceId);
        allocation.setUsername(username);
        allocation.setAllocatedDate(LocalDateTime.now());

        allocationDao.allocate(allocation);

        resourceDao.updateStatus(resourceId, "ALLOCATED");
        logDao.log("RESOURCE_ALLOCATED", username, "Resource ID: " + resourceId, "Resource successfully allocated");

        // Notify user
        com.rms.backend.model.User user = userDao.findByUsername(username);
        if (user != null && user.getEmail() != null && user.isEmailNotifications()) {
            emailService.sendNotification(user.getEmail(),
                    "Resource Allocated",
                    "A new resource (ID " + resourceId + ") has been allocated to you.");
        }
    }

    public void returnResource(int resourceId) {

        allocationDao.completeAllocation(resourceId);
        resourceDao.updateStatus(resourceId, "AVAILABLE");
        logDao.log("RESOURCE_RETURNED", "System", "Resource ID: " + resourceId, "Resource returned to inventory");
    }

    @GetMapping("/allocations")
    public List<Allocation> getAllAllocations() {
        return allocationDao.findAll();
    }

    public void release(int id) {
        allocationDao.releaseById(id);
    }

    public List<Allocation> getActiveAllocationsForUser(String username) {
        return allocationDao.findActiveByUsername(username);
    }
}
