package com.rms.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rms.backend.model.Request;
import com.rms.backend.service.RequestService;

@RestController
@RequestMapping("/api/requests")
public class RequestController {

    private final RequestService service;

    public RequestController(RequestService service) {
        this.service = service;
    }

    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, String> body) {

        Object resourceObj = body.get("resourceId");
        int resourceId = Integer.parseInt(resourceObj.toString());

        String username = body.get("username");

        service.create(resourceId, username);

        return Map.of(
            "success", true,
            "message", "Request created successfully"
        );
    }

    @GetMapping
    public List<Request> getAll() {
        return service.getAll();
    }

    @PostMapping("/approve")
    public void approve(@RequestBody Map<String, String> body) {
        int id = Integer.parseInt(body.get("id"));
        Object resourceObj = body.get("resourceId");
        int resourceId = Integer.parseInt(resourceObj.toString());
        String username = body.get("username");

        service.approve(id, resourceId, username);
    }

    @PostMapping("/reject")
    public void reject(@RequestBody Map<String, String> body) {
        int id = Integer.parseInt(body.get("id"));

        service.reject(id);
    }
}