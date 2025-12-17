package com.notification.service;

import com.notification.model.Notification;
import com.notification.model.NotificationStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NotificationWorker implements Runnable {

    private static final Logger log = LoggerFactory.getLogger(NotificationWorker.class);

    private final QueueService queueService;
    private final NotificationService notificationService;

    public NotificationWorker(QueueService queueService, NotificationService notificationService) {
        this.queueService = queueService;
        this.notificationService = notificationService;
    }

    @Override
    public void run() {
        log.info("Worker thread started: {}", Thread.currentThread().getName());
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Notification notification = queueService.take();
                processNotification(notification);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.warn("Worker interrupted");
            } catch (Exception e) {
                log.error("Error processing notification", e);
            }
        }
    }

    private void processNotification(Notification notification) {
        log.info("Processing notification: {}", notification.getId());
        notificationService.updateStatus(notification.getId(), NotificationStatus.PROCESSING);

        try {
            // Simulate processing time
            Thread.sleep(1000);

            // Mock sending
            sendNotification(notification);

            notificationService.updateStatus(notification.getId(), NotificationStatus.SENT);
            log.info("Notification sent: {}", notification.getId());
        } catch (Exception e) {
            log.error("Failed to send notification: {}", notification.getId(), e);
            handleFailure(notification);
        }
    }

    private void sendNotification(Notification notification) throws Exception {
        log.info("Sending {} to user {}: {}", notification.getType(), notification.getUserId(),
                notification.getMessage());
    }

    private void handleFailure(Notification notification) {
        int maxRetries = 3;
        if (notification.getRetryCount() < maxRetries) {
            notificationService.incrementRetryCount(notification.getId());
            log.info("Retrying notification: {}, attempt {}", notification.getId(), notification.getRetryCount());
            queueService.offer(notification);
        } else {
            notificationService.updateStatus(notification.getId(), NotificationStatus.FAILED);
            log.error("Notification failed after retries: {}", notification.getId());
        }
    }
}
