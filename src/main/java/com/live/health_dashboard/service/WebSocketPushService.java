package com.live.health_dashboard.service;


import com.live.health_dashboard.model.ServiceStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class WebSocketPushService {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketPushService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void broadcast(Collection<ServiceStatus> statuses) {
        messagingTemplate.convertAndSend("/topic/health", statuses);
    }
}
