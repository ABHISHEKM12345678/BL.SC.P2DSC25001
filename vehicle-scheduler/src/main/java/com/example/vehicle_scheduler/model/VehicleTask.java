package com.example.vehicle_scheduler.model;

public class VehicleTask {

    private String taskId;
    private int duration;
    private int impact;

    // Getters & Setters
    public String getTaskId() { return taskId; }
    public void setTaskId(String taskId) { this.taskId = taskId; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public int getImpact() { return impact; }
    public void setImpact(int impact) { this.impact = impact; }
}