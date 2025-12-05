package com.npep.registrationservice.controller;

import com.npep.registrationservice.client.EventClient;
import com.npep.registrationservice.client.UserClient;
import com.npep.registrationservice.model.Event;
import com.npep.registrationservice.model.Registration;
import com.npep.registrationservice.model.User;
import com.npep.registrationservice.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registration")
public class RegistrationController {
    @Autowired
    RegistrationService registrationService;
    @Autowired
    UserClient userClient;
    @Autowired
    EventClient eventClient;

    @PostMapping("/register")
    public ResponseEntity<?> createRegistration(@RequestBody Registration registration) {

        // Get Utilisateur du user service
        User u = userClient.getUserById(registration.getUserId());
        if (u == null) {
            return ResponseEntity.status(404).body("L'utilisateur avec l’ID␣" + registration.getUserId()
                    + "n’existe pas.");
        }
        // Get Utilisateur du event service
        Event e = eventClient.getEventById(registration.getEventId());
        if (e == null) {
            return ResponseEntity.status(404).body("L'evenement avec l’ID␣" + registration.getEventId()
                    + "n’existe pas.");
        }
        // Ajouter dans l'objet registraton
        Registration created = registrationService.addRegistration(Registration.builder()
                .userId(u.getId())
                .eventId(e.getId())
                .ticketUrl(registration.getTicketUrl())
                .status(registration.getStatus())
                .build());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/all")
    public List<Registration> getAllRegistrations() {
        return registrationService.getAllRegistrations();
    }


}
