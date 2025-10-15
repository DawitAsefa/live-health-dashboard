package com.live.health_dashboard.service;


import com.live.health_dashboard.model.ServiceStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class HealthCheckService {

    private final Map<String, ServiceStatus> serviceStatusMap = new ConcurrentHashMap<>();

    @Autowired
    private WebSocketPushService webSocketPushService;

    public HealthCheckService() {
        // Mock services
        List<String> services = List.of("Auth Service", "User Service", "Payment Gateway", "Notification Service");
        for (String name : services) {
            serviceStatusMap.put(name, new ServiceStatus(name));
        }
    }

    public Collection<ServiceStatus> getAllStatuses() {
        return serviceStatusMap.values();
    }

    // Simulated health check every 5 seconds
    @Scheduled(fixedRate = 5000)
    public void checkHealth() {
        serviceStatusMap.forEach((name, status) -> {
            boolean isUp = new Random().nextBoolean(); // Mocking up/down
            status.setUp(isUp);
        });

        webSocketPushService.broadcast(serviceStatusMap.values());
    }
}
