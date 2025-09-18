package com.example.springapp.repository;

import com.example.springapp.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // Find all notifications by user ID
    List<Notification> findAllByUserId(Long userId);

    // JPQL to get unread notifications
    @Query("SELECT n FROM Notification n WHERE n.user.id = :userId AND n.readStatus = false")
    List<Notification> findUnreadByUserId(Long userId);
}
