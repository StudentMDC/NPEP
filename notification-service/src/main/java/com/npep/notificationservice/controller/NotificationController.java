package com.npep.notificationservice.controller;

import com.npep.notificationservice.client.UserClient;
import com.npep.notificationservice.model.Notification;
import com.npep.notificationservice.dto.UserDto;
import com.npep.notificationservice.service.NotificationService;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notification")
public class NotificationController {

    @Autowired
    NotificationService notificationService;
    @Autowired
    UserClient userClient;

    @PostMapping("/send")
    public ResponseEntity<?> createNotification(@RequestBody Notification notification) {
        UserDto u;
        try {
            u = userClient.getUserById(notification.getUserId());
        } catch (FeignException.NotFound e) {
            System.out.println("FROM THE FeignException");
            return ResponseEntity.status(404)
                    .body("L'utilisateur avec l’ID " + notification.getUserId() + " n’existe pas.");
        }
        if (u == null) {
            return ResponseEntity.status(404)
                    .body("L'utilisateur avec l’ID " + notification.getUserId() + " n’existe pas.");
        }
        // Ajouter dans l'objet notification
        Notification created = notificationService.sendNotification(Notification.builder()
                .userId(u.getId())
                .message(notification.getMessage())
                .isRead(false)
                .build());

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/all")
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Notification>> getUserNotifications(@PathVariable Integer userId) {
        return ResponseEntity.ok(notificationService.getUserNotifications(userId));
    }

    @GetMapping("/user/{userId}/unread")
    public ResponseEntity<List<Notification>> getUnreadNotifications(@PathVariable Integer userId) {
        List<Notification> unreadNotifications = notificationService.getUnreadNotifications(userId);
        return ResponseEntity.ok(unreadNotifications);
    }

    @GetMapping("/user/{userId}/unread/count")
    public ResponseEntity<Long> getUnreadCount(@PathVariable Integer userId) {
        Long count = notificationService.getUnreadCount(userId);
        return ResponseEntity.ok(count);
    }

    @PutMapping("/{notificationId}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Integer notificationId) {
        try {
            notificationService.markAsRead(notificationId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Notification non trouvée");
        }
    }

    @PutMapping("/user/{userId}/read-all")
    public ResponseEntity<?> markAllAsRead(@PathVariable Integer userId) {
        notificationService.markAllAsRead(userId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/debug")
    public String debug() {
        Notification r = Notification.builder()
                .userId(10)
                .message("abc")
                .build();

        return r.toString();
    }
}
