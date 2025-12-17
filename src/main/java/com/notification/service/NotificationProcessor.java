package com.notification.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class NotificationProcessor {

    private final QueueService queueService;
    private final NotificationService notificationService;
    private ExecutorService executorService;

    @Value("${notification.worker.threads:5}")
    private int threadCount;

    public NotificationProcessor(QueueService queueService, NotificationService notificationService) {
        this.queueService = queueService;
        this.notificationService = notificationService;
    }

    @PostConstruct
    public void startWorkers() {
        executorService = Executors.newFixedThreadPool(threadCount);
        for (int i = 0; i < threadCount; i++) {
            executorService.submit(new NotificationWorker(queueService, notificationService));
        }
    }

    @PreDestroy
    public void stopWorkers() {
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }
}
