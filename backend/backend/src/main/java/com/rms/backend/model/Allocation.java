package com.rms.backend.model;

import java.time.LocalDateTime;

public class Allocation {

	private int id;
	private int resourceId;
	private String username;
	private LocalDateTime allocatedDate;
	private LocalDateTime returnDate;
	private String status;
	private String resourceName;
	private String resourceType;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getResourceId() {
		return resourceId;
	}

	public void setResourceId(int resourceId) {
		this.resourceId = resourceId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public LocalDateTime getAllocatedDate() {
		return allocatedDate;
	}

	public void setAllocatedDate(LocalDateTime allocatedDate) {
		this.allocatedDate = allocatedDate;
	}

	public LocalDateTime getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDateTime returnDate) {
		this.returnDate = returnDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getResourceName() {
		return resourceName;
	}

	public void setResourceName(String resourceName) {
		this.resourceName = resourceName;
	}

	public String getResourceType() {
		return resourceType;
	}

	public void setResourceType(String resourceType) {
		this.resourceType = resourceType;
	}

}