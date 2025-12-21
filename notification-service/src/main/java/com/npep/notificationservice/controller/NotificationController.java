package com.npep.notificationservice.controller;

import com.npep.notificationservice.client.UserClient;
import com.npep.notificationservice.event.RegistrationConsumer;
import com.npep.notificationservice.model.Notification;
import com.npep.notificationservice.dto.UserDto;
import com.npep.notificationservice.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    NotificationService notificationService;
    @Autowired
    UserClient userClient;

    @PostMapping("/send")
    public ResponseEntity<?> createNotification(@RequestBody Notification notification) {
        // Get Utilisateur du user service
        UserDto u = userClient.getUserById(notification.getUserId());
        if (u == null) {
            return ResponseEntity.status(404).body("L'utilisateur avec l’ID␣" + notification.getUserId()
                    + "n’existe pas.");
        }
        // Ajouter dans l'objet notification
        Notification created = notificationService.sendNotification(Notification.builder()
                .userId(u.getId())
                .message(notification.getMessage())
                .type(notification.getType())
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

    @GetMapping("/debug")
    public String debug() {
        Notification r = Notification.builder()
                .userId(10)
                .message("abc")
                .type(Notification.NotificationType.SMS)
                .build();

        return r.toString();
    }
}
