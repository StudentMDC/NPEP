package com.npep.eventservice.controller;

import com.npep.eventservice.model.Event;
import com.npep.eventservice.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/events")
//@RequiredArgsConstructor
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    // Créer un événement
    @PostMapping
    public Event create(@RequestBody Event event) {
        try {
            return service.create(event);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }


    // Récupérer tous les événements
    @GetMapping
    public List<Event> getAll() {
        return service.getAll();
    }

    // Récupérer un événement par ID
    @GetMapping("/{id}")
    public Event getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    // Mettre à jour un événement
    @PutMapping("/{id}")
    public Event update(@PathVariable Integer id, @RequestBody Event eventDetails) {
        return service.update(id, eventDetails);
    }

    // Supprimer un événement
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        boolean deleted = service.delete(id);
        return deleted ? "Event deleted successfully" : "Event not found";
    }

    // Récupérer tous les événements d’une catégorie
    @GetMapping("/category/{category}")
    public List<Event> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    // Récupérer tous les événements créés par un utilisateur PRO
    @GetMapping("/creator/{proUserId}")
    public List<Event> getByCreator(@PathVariable Integer proUserId) {
        return service.getByCreator(proUserId);
    }
}
