package com.example.vehicle_scheduler.controller;

import com.example.vehicle_scheduler.model.VehicleTask;
import com.example.vehicle_scheduler.service.SchedulerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/scheduler")
public class SchedulerController {

    private final SchedulerService service;

    public SchedulerController(SchedulerService service) {
        this.service = service;
    }

    @PostMapping("/optimize")
    public Map<String, Object> optimize(
            @RequestBody List<VehicleTask> tasks,
            @RequestParam int maxHours
    ) {
        return service.optimize(tasks, maxHours);
    }
}