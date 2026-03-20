package com.rms.backend.model;

import java.time.LocalDate;

public class Assignment {

    private int id;
    private int userId;
    private int resourceId;
    private LocalDate assignedDate;

    public Assignment() {}

    public Assignment(int id, int userId, int resourceId, LocalDate assignedDate) {
        this.id = id;
        this.userId = userId;
        this.resourceId = resourceId;
        this.assignedDate = assignedDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getResourceId() { return resourceId; }
    public void setResourceId(int resourceId) { this.resourceId = resourceId; }

    public LocalDate getAssignedDate() { return assignedDate; }
    public void setAssignedDate(LocalDate assignedDate) { this.assignedDate = assignedDate; }
}