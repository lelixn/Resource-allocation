package com.rms.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rms.backend.dao.RequestDao;
import com.rms.backend.model.Request;

@Service
public class RequestService {

    private final RequestDao requestDao;
    private final AllocationService allocationService;

    public RequestService(RequestDao requestDao, AllocationService allocationService) {
        this.requestDao = requestDao;
        this.allocationService = allocationService;
    }

    public void create(int resourceId, String username) {
        requestDao.create(resourceId, username);
    }

    public List<Request> getAll() {
        return requestDao.getAll();
    }

    public void approve(int id, int resourceId, String username) {
        requestDao.updateStatus(id, "APPROVED");

        // 🔥 AUTO ALLOCATE
        allocationService.allocateResource(resourceId, username);
    }

    public void reject(int id) {
        requestDao.updateStatus(id, "REJECTED");
    }
}