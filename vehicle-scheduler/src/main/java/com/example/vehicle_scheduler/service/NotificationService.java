package com.example.vehicle_scheduler.service;

import com.example.vehicle_scheduler.entity.Notification;
import com.example.vehicle_scheduler.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class NotificationService {

    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public List<Notification> getAll(Long studentId) {
        return repo.findByStudentIdOrderByCreatedAtDesc(studentId);
    }

    public Notification create(Notification n) {
        return repo.save(n);
    }

    public Notification markAsRead(UUID id) {
        Notification n = repo.findById(id).orElseThrow();
        n.setRead(true);
        return repo.save(n);
    }

    public void markAllAsRead(Long studentId) {
        List<Notification> list = repo.findByStudentIdAndIsReadFalse(studentId);
        for (Notification n : list) {
            n.setRead(true);
        }
        repo.saveAll(list);
    }
}