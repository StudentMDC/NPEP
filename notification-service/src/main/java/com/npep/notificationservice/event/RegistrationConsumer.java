package com.npep.notificationservice.event;

import com.npep.notificationservice.client.EventClient;
import com.npep.notificationservice.client.UserClient;
import com.npep.notificationservice.dto.EventDto;
import com.npep.notificationservice.dto.RegistrationDto;
import com.npep.notificationservice.dto.UserDto;
import com.npep.notificationservice.model.Notification;
import com.npep.notificationservice.service.NotificationService;
import feign.FeignException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RegistrationConsumer {

    private final NotificationService notificationService;
    private final UserClient userClient;
    private final EventClient eventClient;


    public RegistrationConsumer(NotificationService notificationService, UserClient userClient, EventClient eventClient) {
        this.notificationService = notificationService;
        this.userClient = userClient;
        this.eventClient = eventClient;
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

        EventDto event;
        try {
            event = eventClient.getEventById(registrationDto.getEventId());
        } catch (FeignException e) {
            System.out.println("Event not found: " + registrationDto.getEventId());
            event = null;
        }

        String message;
        if (event != null && event.getTitle() != null) {
            message = "Vous êtes inscrit à l'événement : " + event.getTitle();
        } else {
            message = "Vous êtes inscrit à l'événement " + registrationDto.getEventId();
        }

        // Send notification
        notificationService.sendNotification(Notification.builder()
                .userId(u.getId())
                .message(message)
                .build());

        System.out.println("Notification sent to user: " + u.getEmail());
    }
}
