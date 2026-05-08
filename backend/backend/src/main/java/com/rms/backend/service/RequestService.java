package com.rms.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rms.backend.dao.RequestDao;
import com.rms.backend.dao.ActivityLogDao;
import com.rms.backend.model.Request;

@Service
public class RequestService {

    private final RequestDao requestDao;
    private final AllocationService allocationService;
    private final ActivityLogDao activityLogDao;
    private final com.rms.backend.dao.UserDao userDao;
    private final EmailService emailService;

    public RequestService(RequestDao requestDao, AllocationService allocationService, ActivityLogDao activityLogDao, com.rms.backend.dao.UserDao userDao, EmailService emailService) {
        this.requestDao = requestDao;
        this.allocationService = allocationService;
        this.activityLogDao = activityLogDao;
        this.userDao = userDao;
        this.emailService = emailService;
    }

    public void create(int resourceId, String username) {
        requestDao.create(resourceId, username);
        activityLogDao.log("REQUEST_CREATED", username, "Resource ID: " + resourceId, "New resource request submitted");
    }

    public List<Request> getAll() {
        return requestDao.getAll();
    }

    public void approve(int id, int resourceId, String username) {
        requestDao.updateStatus(id, "APPROVED");
        activityLogDao.log("REQUEST_APPROVED", "Admin", "Request ID: " + id, "Request approved for " + username);

        // Notify user
        com.rms.backend.model.User user = userDao.findByUsername(username);
        if (user != null && user.getEmail() != null && user.isEmailNotifications()) {
            emailService.sendNotification(user.getEmail(), 
                "Resource Request Approved", 
                "Your request for resource ID " + resourceId + " has been approved and automatically allocated to you.");
        }

        // 🔥 AUTO ALLOCATE
        allocationService.allocateResource(resourceId, username);
    }

    public void reject(int id) {
        requestDao.updateStatus(id, "REJECTED");
        activityLogDao.log("REQUEST_REJECTED", "Admin", "Request ID: " + id, "Resource request denied");

        // Notify user
        Request req = requestDao.getAll().stream().filter(r -> r.getId() == id).findFirst().orElse(null);
        if (req != null) {
            com.rms.backend.model.User user = userDao.findByUsername(req.getUsername());
            if (user != null && user.getEmail() != null && user.isEmailNotifications()) {
                emailService.sendNotification(user.getEmail(), 
                    "Resource Request Rejected", 
                    "We're sorry, but your resource request (ID " + id + ") has been denied by the administrator.");
            }
        }
    }
}