error id: file:///C:/Users/HP/Downloads/vehicle-scheduler/vehicle-scheduler/src/main/java/com/example/vehicle_scheduler/controller/NotificationController.java:_empty_/NotificationService#
file:///C:/Users/HP/Downloads/vehicle-scheduler/vehicle-scheduler/src/main/java/com/example/vehicle_scheduler/controller/NotificationController.java
empty definition using pc, found symbol in pc: _empty_/NotificationService#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 383
uri: file:///C:/Users/HP/Downloads/vehicle-scheduler/vehicle-scheduler/src/main/java/com/example/vehicle_scheduler/controller/NotificationController.java
text:
```scala
package com.example.vehicle_scheduler.controller;


import com.example.vehicle_scheduler.entity.Notification;
import com.example.vehicle_scheduler.service.NotificationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final Notific@@ationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @GetMapping
    public List<Notification> getAll(@RequestParam Long studentId) {
        return service.getAll(studentId);
    }

    @PostMapping
    public Notification create(@RequestBody Notification n) {
        return service.create(n);
    }

    @PatchMapping("/{id}/read")
    public Notification markRead(@PathVariable Long id) {
        return service.markAsRead(id);
    }

    @PostMapping("/read-all")
    public String markAll(@RequestParam Long studentId) {
        service.markAllAsRead(studentId);
        return "done";
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/NotificationService#