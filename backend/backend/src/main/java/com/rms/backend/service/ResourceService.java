package com.rms.backend.service;

import com.rms.backend.dao.ResourceDao;
import com.rms.backend.model.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ResourceService {

    private final ResourceDao resourceDao;

    public ResourceService(ResourceDao resourceDao) {
        this.resourceDao = resourceDao;
    }

    public void create(Resource resource) {
        resource.setStatus("AVAILABLE");
        resourceDao.save(resource);
    }

    public List<Resource> getAll() {
        return resourceDao.findAll();
    }

    public void delete(int id) {
        resourceDao.delete(id);
    }
    
    public void updateResource(int id, String name, String type) {
        resourceDao.update(id, name, type);
    }
    
    
    public Map<String, Integer> getDashboardStats() {

        int total = resourceDao.countAll();
        int available = resourceDao.countByStatus("AVAILABLE");
        int allocated = resourceDao.countByStatus("ALLOCATED");

        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", total);
        stats.put("available", available);
        stats.put("allocated", allocated);

        return stats;
    }
}