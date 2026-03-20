package com.rms.backend.model;

import jakarta.validation.constraints.NotBlank;

public class Resource {

    private int id;
    
    @NotBlank
    private String name;
    @NotBlank
    private String type;
    private String status;

    public Resource() {}

    public Resource(int id, String name, String type, String status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}