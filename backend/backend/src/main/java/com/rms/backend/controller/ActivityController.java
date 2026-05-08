package com.rms.backend.controller;

import java.util.List;

import com.rms.backend.dao.ActivityLogDao;
import com.rms.backend.model.ActivityLog;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/activity")
public class ActivityController {

    private final ActivityLogDao activityLogDao;

    public ActivityController(ActivityLogDao activityLogDao) {
        this.activityLogDao = activityLogDao;
    }

    @GetMapping
    public List<ActivityLog> getActivity() {
        return activityLogDao.getAll();
    }
}
