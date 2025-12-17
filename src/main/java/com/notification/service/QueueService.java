package com.notification.service;

import com.notification.model.Notification;
import org.springframework.stereotype.Service;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class QueueService {
    
    private final BlockingQueue<Notification> queue;

    public QueueService() {
        // Capacity can be configured, default to Integer.MAX_VALUE or a specific limit
        this.queue = new LinkedBlockingQueue<>();
    }

    public boolean offer(Notification notification) {
        return queue.offer(notification);
    }

    public Notification take() throws InterruptedException {
        return queue.take();
    }

    public int size() {
        return queue.size();
    }
}
