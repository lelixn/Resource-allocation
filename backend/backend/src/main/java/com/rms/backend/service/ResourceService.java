package com.rms.backend.service;

import com.rms.backend.dao.ResourceDao;
import com.rms.backend.dao.ActivityLogDao;
import com.rms.backend.model.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ResourceService {

    private final ResourceDao resourceDao;
    private final ActivityLogDao activityLogDao;

    public ResourceService(ResourceDao resourceDao, ActivityLogDao activityLogDao) {
        this.resourceDao = resourceDao;
        this.activityLogDao = activityLogDao;
    }

    public void create(Resource resource) {
        resource.setStatus("AVAILABLE");
        resourceDao.save(resource);
        activityLogDao.log("RESOURCE_ADDED", "Admin", resource.getName(), "New resource added to inventory");
    }

    public List<Resource> getAll() {
        return resourceDao.findAll();
    }

    public void delete(int id) {
        activityLogDao.log("RESOURCE_DELETED", "Admin", "ID: " + id, "Resource removed from inventory");
        resourceDao.delete(id);
    }
    
    public void updateResource(int id, String name, String type) {
        resourceDao.update(id, name, type);
    }
    
    public void updateStatus(int id, String status) {
        resourceDao.updateStatus(id, status);
    }
    
    public Map<String, Integer> getDashboardStats() {

        int total = resourceDao.countAll();
        int available = resourceDao.countByStatus("AVAILABLE");
        int allocated = resourceDao.countActiveAllocations();

        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", total);
        stats.put("available", available);
        stats.put("allocated", allocated);

        return stats;
    }
}