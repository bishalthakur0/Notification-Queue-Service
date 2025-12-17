package com.notification.service;

import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class NotificationQueueService {

    private final BlockingQueue<UUID> queue;

    public NotificationQueueService() {
        // Queue size can be configurable, defaulting to 1000 for now
        this.queue = new LinkedBlockingQueue<>(1000);
    }

    public void push(UUID notificationId) {
        if (!queue.offer(notificationId)) {
            throw new RuntimeException("Notification queue is full");
        }
    }

    public UUID take() throws InterruptedException {
        return queue.take();
    }
}
