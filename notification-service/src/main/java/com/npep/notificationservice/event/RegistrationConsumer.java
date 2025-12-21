package com.npep.notificationservice.event;

import com.npep.notificationservice.client.UserClient;
import com.npep.notificationservice.dto.RegistrationDto;
import com.npep.notificationservice.dto.UserDto;
import com.npep.notificationservice.model.Notification;
import com.npep.notificationservice.service.NotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RegistrationConsumer {

    private final NotificationService notificationService;
    private final UserClient userClient;

    public RegistrationConsumer(NotificationService notificationService, UserClient userClient) {
        this.notificationService = notificationService;
        this.userClient = userClient;
    }

    @RabbitListener(queues = "registration.queue")
    public void handleRegistrationCreated(RegistrationDto registrationDto) {
        System.out.println("📩 Registration received: " + registrationDto.getId());

        // Get user info via REST
        UserDto u = userClient.getUserById(registrationDto.getUserId());
        if (u == null) {
            System.out.println("User not found: " + registrationDto.getUserId());
            return;
        }

        // Send notification
        notificationService.sendNotification(Notification.builder()
                .userId(u.getId())
                .message("You are registered for event " + registrationDto.getEventId())
                .type(Notification.NotificationType.EMAIL)
                .build());

        System.out.println("Notification sent to user: " + u.getEmail());
    }
}
