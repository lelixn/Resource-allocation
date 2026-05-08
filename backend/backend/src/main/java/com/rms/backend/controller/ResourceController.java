package com.rms.backend.controller;

import com.rms.backend.model.Resource;
import com.rms.backend.service.ResourceService;
import org.springframework.web.bind.annotation.*;
import com.rms.backend.dto.ApiResponse;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {

    private final ResourceService resourceService;

    public ResourceController(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @PostMapping
    public ApiResponse<String> createResource(@RequestBody Resource resource) {

        resourceService.create(resource);

        return new ApiResponse<>(
                true,
                "Resource created successfully",
                null);
    }

    @GetMapping
    public List<Resource> getAllResources() {
        return resourceService.getAll();
    }

    @GetMapping("/stats")
    public ApiResponse<Map<String, Integer>> getStats() {

        return new ApiResponse<>(
                true,
                "Dashboard stats fetched",
                resourceService.getDashboardStats());
    }

    @PutMapping("/{id}")
    public Map<String, Object> updateResource(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {

        String name = body.get("name");
        String type = body.get("type");

        resourceService.updateResource(id, name, type);

        return Map.of(
                "success", true,
                "message", "Resource updated successfully");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteResource(@PathVariable int id) {

        resourceService.delete(id);

        return new ApiResponse<>(
                true,
                "Resource deleted successfully",
                null);
    }

    @PatchMapping("/{id}/status")
    public ApiResponse<String> updateStatus(@PathVariable int id, @RequestBody Map<String, String> body) {
        String status = body.get("status");
        if ("DEACTIVATED".equalsIgnoreCase(status)) {
            status = "NOT_AVAILABLE";
        }
        resourceService.updateStatus(id, status);
        return new ApiResponse<>(true, "Status updated successfully", null);
    }
}