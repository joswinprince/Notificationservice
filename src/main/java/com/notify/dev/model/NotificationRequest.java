package com.notify.dev.model;

import jakarta.validation.constraints.NotBlank;

public class NotificationRequest {

    @NotBlank
    private String userId;

    @NotBlank
    private String message;

    private String channel;

    // Constructors, getters, setters
}
