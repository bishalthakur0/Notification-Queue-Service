package com.notification.controller;

import com.notification.dto.NotificationRequest;
import com.notification.dto.NotificationResponse;
import com.notification.model.Notification;
import com.notification.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public ResponseEntity<NotificationResponse> sendNotification(@RequestBody NotificationRequest request) {
        Notification notification = notificationService.ingestNotification(
                request.getUserId(),
                request.getType(),
                request.getMessage());
        return ResponseEntity.accepted().body(
                new NotificationResponse(notification.getId(), notification.getStatus()));
    }

    @GetMapping("/{notificationId}")
    public ResponseEntity<NotificationResponse> getNotificationStatus(@PathVariable UUID notificationId) {
        Notification notification = notificationService.getNotification(notificationId);
        if (notification == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(
                new NotificationResponse(notification.getId(), notification.getStatus()));
    }
}
