package com.rms.backend.model;


public class ActivityLog {
    private int id;
    private String actionType;
    private String username;
    private String resourceName;
    private String details;
    private Object createdAt; // Using Object to handle both LocalDateTime and String/Array from DB

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getResourceName() { return resourceName; }
    public void setResourceName(String resourceName) { this.resourceName = resourceName; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public Object getCreatedAt() { return createdAt; }
    public void setCreatedAt(Object createdAt) { this.createdAt = createdAt; }
}
