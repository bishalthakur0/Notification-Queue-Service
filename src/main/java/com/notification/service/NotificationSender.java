package com.notification.service;

import com.notification.model.Notification;

public interface NotificationSender {
    void send(Notification notification) throws Exception;
}
