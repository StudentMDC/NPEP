package com.npep.registrationservice.controller;

import com.npep.registrationservice.client.EventClient;
import com.npep.registrationservice.client.UserClient;
import com.npep.registrationservice.event.RegistrationPublisher;
import com.npep.registrationservice.dto.EventDto;
import com.npep.registrationservice.model.Registration;
import com.npep.registrationservice.dto.UserDto;
import com.npep.registrationservice.service.RegistrationService;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {
    @Autowired
    RegistrationService registrationService;
    @Autowired
    UserClient userClient;
    @Autowired
    EventClient eventClient;
    @Autowired
    RegistrationPublisher registrationPublisher;


    @PostMapping("/register")
    public ResponseEntity<?> createRegistration(@RequestBody Registration registration) {

        // Get Utilisateur du user service
        UserDto u;
        try {
            u = userClient.getUserById(registration.getUserId());
        } catch (FeignException.NotFound e) {
            return ResponseEntity.status(404)
                    .body("L'utilisateur avec l’ID " + registration.getUserId() + " n’existe pas.");
        }
        if (u == null) {
            return ResponseEntity.status(404)
                    .body("L'utilisateur avec l’ID " + registration.getUserId() + " n’existe pas.");
        }
        // Get event du event service
        EventDto e;
        try {
            e = eventClient.getEventById(registration.getEventId());
        } catch (FeignException.NotFound exception) {
            return ResponseEntity.status(404)
                    .body("L'événement avec l’ID " + registration.getEventId() + " n’existe pas.");
        }
        if (e == null) {
            return ResponseEntity.status(404)
                    .body("L'événement avec l’ID " + registration.getEventId() + " n’existe pas.");
        }
        // Ajouter dans l'objet registraton
        Registration created = registrationService.addRegistration(Registration.builder()
                .userId(u.getId())
                .eventId(e.getId())
                .ticketUrl(registration.getTicketUrl())
                .status(registration.getStatus())
                .build());

        // Publier l'événement RabbitMQ
        registrationPublisher.sendRegistration(created);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/all")
    public List<Registration> getAllRegistrations() {
        return registrationService.getAllRegistrations();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Registration>> getUserRegistrations(@PathVariable Integer userId) {
        List<Registration> registrations = registrationService.getUserRegistrations(userId);
        return ResponseEntity.ok(registrations);
    }


}
