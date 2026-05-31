package com.ftn.winerec.model;

import com.ftn.winerec.model.enums.NotificationPriority;
import com.ftn.winerec.model.enums.NotificationType;

import java.time.LocalDateTime;

public class Notification {
    private User user;
    private NotificationType type;
    private String message;
    private NotificationPriority priority;
    private LocalDateTime createdAt;
    private boolean read;

    public Notification() {
    }

    public Notification(User user, NotificationType type, String message,
                        NotificationPriority priority, LocalDateTime createdAt) {
        this.user = user;
        this.type = type;
        this.message = message;
        this.priority = priority;
        this.createdAt = createdAt;
        this.read = false;
    }

    public User getUser() {
        return user;
    }

    public NotificationType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public NotificationPriority getPriority() {
        return priority;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isRead() {
        return read;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPriority(NotificationPriority priority) {
        this.priority = priority;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setRead(boolean read) {
        this.read = read;
    }
}
