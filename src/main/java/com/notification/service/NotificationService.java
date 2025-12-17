package com.notification.service;

import com.notification.model.Notification;
import com.notification.model.NotificationStatus;
import com.notification.model.NotificationType;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class NotificationService {

    private final QueueService queueService;
    private final Map<UUID, Notification> notificationStore = new ConcurrentHashMap<>();

    public NotificationService(QueueService queueService) {
        this.queueService = queueService;
    }

    public Notification ingestNotification(String userId, NotificationType type, String message) {
        Notification notification = new Notification();
        notification.setId(UUID.randomUUID());
        notification.setUserId(userId);
        notification.setType(type);
        notification.setMessage(message);
        notification.setStatus(NotificationStatus.PENDING);
        notification.setRetryCount(0);
        notification.setCreatedAt(LocalDateTime.now());

        notificationStore.put(notification.getId(), notification);
        queueService.offer(notification);
        return notification;
    }

    public Notification getNotification(UUID id) {
        return notificationStore.get(id);
    }

    public void updateStatus(UUID id, NotificationStatus status) {
        Notification notification = notificationStore.get(id);
        if (notification != null) {
            notification.setStatus(status);
        }
    }

    public void incrementRetryCount(UUID id) {
        Notification notification = notificationStore.get(id);
        if (notification != null) {
            notification.setRetryCount(notification.getRetryCount() + 1);
        }
    }
}
