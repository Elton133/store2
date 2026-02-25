package com.eltonlearning.store2;

public class NotificationManager {
    private final NotificationService notificationService;

    public NotificationManager(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void sendMessage(String message, String recipientEmail){
        notificationService.send(message, recipientEmail);
    }
}
