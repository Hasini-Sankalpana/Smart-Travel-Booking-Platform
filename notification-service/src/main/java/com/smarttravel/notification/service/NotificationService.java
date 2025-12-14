package com.smarttravel.notification.service;

import com.smarttravel.notification.dto.NotificationRequest;
import com.smarttravel.notification.dto.NotificationResponse;
import com.smarttravel.notification.entity.Notification;
import com.smarttravel.notification.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;

    @Autowired
    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public NotificationResponse sendNotification(NotificationRequest request) {
        String notificationId = UUID.randomUUID().toString();
        LocalDateTime sentAt = LocalDateTime.now();
        
        Notification notification = new Notification(
                notificationId,
                request.getUserId(),
                request.getMessage(),
                request.getType(),
                "SENT",
                sentAt
        );
        notification = notificationRepository.save(notification);
        
        return new NotificationResponse(
                notification.getNotificationId(),
                notification.getUserId(),
                notification.getMessage(),
                notification.getType(),
                notification.getStatus(),
                notification.getSentAt()
        );
    }
}

