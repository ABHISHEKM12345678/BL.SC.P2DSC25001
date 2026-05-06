package com.example.vehicle_scheduler.controller;

import com.example.vehicle_scheduler.entity.Notification;
import com.example.vehicle_scheduler.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    // GET
    @GetMapping
    public List<Notification> getAll(@RequestParam Long studentId) {
        return service.getAll(studentId);
    }

    // POST
    @PostMapping
    public Notification create(@RequestBody Notification n) {
        return service.create(n);
    }

    // PATCH (IMPORTANT: UUID instead of Long)
    @PatchMapping("/{id}/read")
    public Notification markRead(@PathVariable UUID id) {
        return service.markAsRead(id);
    }

    // POST read all
    @PostMapping("/read-all")
    public String markAll(@RequestParam Long studentId) {
        service.markAllAsRead(studentId);
        return "All notifications marked as read";
    }
}