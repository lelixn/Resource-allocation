package com.rms.backend.service;

import com.rms.backend.dao.AssignmentDao;
import com.rms.backend.dao.ResourceDao;
import org.springframework.stereotype.Service;

@Service
public class AssignmentService {

    private final AssignmentDao assignmentDao;
    private final ResourceDao resourceDao;

    public AssignmentService(AssignmentDao assignmentDao, ResourceDao resourceDao) {
        this.assignmentDao = assignmentDao;
        this.resourceDao = resourceDao;
    }

    public void assignResource(int userId, int resourceId) {
        assignmentDao.assign(userId, resourceId);
        resourceDao.updateStatus(resourceId, "ASSIGNED");
    }
}