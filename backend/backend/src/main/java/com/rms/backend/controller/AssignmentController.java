package com.rms.backend.controller;

import com.rms.backend.service.AssignmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/manager")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping("/assign")
    public String assignResource(@RequestParam int userId,
                                 @RequestParam int resourceId) {

        assignmentService.assignResource(userId, resourceId);
        return "Resource assigned successfully!";
    }
}