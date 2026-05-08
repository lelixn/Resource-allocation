package com.rms.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rms.backend.dto.ApiResponse;
import com.rms.backend.model.Allocation;
import com.rms.backend.service.AllocationService;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {

    @Autowired
    private AllocationService allocationService;

    @PostMapping("/{resourceId}")
    public ApiResponse<String> allocate(@PathVariable int resourceId,
            @RequestParam String username) {

        allocationService.allocateResource(resourceId, username);

        return new ApiResponse<>(true, "Resource allocated successfully", null);
    }

    @PutMapping("/return/{resourceId}")
    public ApiResponse<String> returnResource(@PathVariable int resourceId) {

        allocationService.returnResource(resourceId);

        return new ApiResponse<>(true, "Resource returned successfully", null);
    }

    @GetMapping
    public ApiResponse<List<Allocation>> getAll() {
        return new ApiResponse<>(true, "Allocations fetched",
                allocationService.getAllAllocations());
    }

    @DeleteMapping("/{id}")
    public void release(@PathVariable int id) {
        allocationService.release(id);
    }

    @GetMapping("/my/{username:.+}")
    public ApiResponse<List<Allocation>> getMyAllocations(@PathVariable String username) {
        return new ApiResponse<>(true, "My allocations fetched",
                allocationService.getActiveAllocationsForUser(username));
    }
}