package com.example.springapp.service;

import com.example.springapp.model.Notification;
import com.example.springapp.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // Create or Update Notification
    public Notification saveNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    // Get all notifications of a user
    public List<Notification> getAllNotificationsByUser(Long userId) {
        return notificationRepository.findAllByUserId(userId);
    }

    // Get unread notifications (JPQL)
    public List<Notification> getUnreadNotifications(Long userId) {
        return notificationRepository.findUnreadByUserId(userId);
    }

    // Mark notification as read
    public Notification markAsRead(Long id) {
        return notificationRepository.findById(id)
                .map(notification -> {
                    notification.setReadStatus(true);

                    return notificationRepository.save(notification);
                })
                .orElse(null);
    }

    // Delete notification
    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
