package com.notify.dev.controller;

import com.example.notification.model.NotificationRequest;
import com.notify.dev.service.NotificationProducerService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationProducerService notificationProducerService;

    public NotificationController(NotificationProducerService notificationProducerService) {
        this.notificationProducerService = notificationProducerService;
    }

    @PostMapping
    public ResponseEntity<String> sendNotification(@Valid @RequestBody NotificationRequest notificationRequest) {
        // Convert NotificationRequest to a simple string message or JSON
        String message = String.format("User: %s, Message: %s, Channel: %s",
                notificationRequest.getUserId(),
                notificationRequest.getMessage(),
                notificationRequest.getChannel());

        notificationProducerService.sendNotification(message);

        return ResponseEntity.accepted().body("Notification queued");
    }
}
