package com.notification.service;

import com.notification.model.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class MockNotificationSender implements NotificationSender {

    private static final Logger logger = LoggerFactory.getLogger(MockNotificationSender.class);
    private final Random random = new Random();

    @Override
    public void send(Notification notification) throws Exception {
        // Simulate network delay
        Thread.sleep(100 + random.nextInt(400)); // 100-500ms delay

        // Simulate 20% random failure
        if (random.nextInt(10) < 2) {
            logger.error("Failed to send notification: {}", notification.getId());
            throw new RuntimeException("Simulated 3rd party provider failure");
        }

        logger.info("Successfully sent {} notification (ID: {}) to user {}: {}",
                notification.getType(), notification.getId(), notification.getUserId(), notification.getMessage());
    }
}
