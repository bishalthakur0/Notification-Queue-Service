package com.notification.dto;

import com.notification.model.NotificationStatus;
import java.util.UUID;

public class NotificationResponse {
    private UUID notificationId;
    private NotificationStatus status;

    public NotificationResponse(UUID notificationId, NotificationStatus status) {
        this.notificationId = notificationId;
        this.status = status;
    }

    public UUID getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(UUID notificationId) {
        this.notificationId = notificationId;
    }

    public NotificationStatus getStatus() {
        return status;
    }

    public void setStatus(NotificationStatus status) {
        this.status = status;
    }
}
