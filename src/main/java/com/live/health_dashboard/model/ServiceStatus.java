package com.live.health_dashboard.model;

import java.time.LocalDateTime;

public class ServiceStatus {
    private String name;
    private boolean up;
    private LocalDateTime lastChecked;

    public ServiceStatus(String name) {
        this.name = name;
        this.up = false;
        this.lastChecked = LocalDateTime.now();
    }

    public String getName() { return name; }
    public boolean isUp() { return up; }
    public LocalDateTime getLastChecked() { return lastChecked; }

    public void setUp(boolean up) {
        this.up = up;
        this.lastChecked = LocalDateTime.now();
    }
}
