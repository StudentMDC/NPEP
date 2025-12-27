package com.npep.notificationservice.repository;

import com.npep.notificationservice.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
    List<Notification> findByUserId(Integer userId);

    List<Notification> findByUserIdAndIsReadFalse(Integer userId);

    Long countByUserIdAndIsReadFalse(Integer userId);
}
