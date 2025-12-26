package com.npep.eventservice.service;

import com.npep.eventservice.client.UserClient;
import com.npep.eventservice.model.Event;
import com.npep.eventservice.dto.UserDto;
import com.npep.eventservice.repository.EventRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import feign.FeignException;

@Service
public class EventService {

    private final EventRepository repo;
    private final UserClient userClient;

    public EventService(EventRepository repo, UserClient userClient) {
        this.repo = repo;
        this.userClient = userClient;
    }

    // Créer un événement (seulement si l'utilisateur est PRO)
    public ResponseEntity<?> create(Event event) {
        UserDto creator;

        try {
            creator = userClient.getUserById(event.getCreatedBy());
        } catch (FeignException.NotFound e) {
            return ResponseEntity.status(404)
                    .body("L'utilisateur avec l’ID " + event.getCreatedBy() + " n’existe pas.");
        }
        if (creator == null) {
            return ResponseEntity.status(404)
                    .body("L'utilisateur avec l’ID " + event.getCreatedBy() + " n’existe pas.");
        }
        if (creator.getRole() != UserDto.Role.PRO) {
            return ResponseEntity.status(404)
                    .body("Seuls les utilisateurs PRO peuvent créer des événements.");
        }

        repo.save(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }


    // Récupérer tous les événements
    public List<Event> getAll() {
        return repo.findAll();
    }

    // Récupérer un événement par ID
    public Event getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Récupérer un événement avec infos du créateur
    public Event getByIdWithCreator(Integer id) {
        Event event = repo.findById(id).orElse(null);
        if (event != null) {
            UserDto creator = userClient.getUserById(event.getCreatedBy());
            if (creator != null) {
                System.out.println("Créé par : " + creator.getName() + " (" + creator.getRole() + ")");
            }
        }
        return event;
    }

    // Mettre à jour un événement
    public Event update(Integer id, Event eventDetails) {
        return repo.findById(id).map(event -> {
            event.setTitle(eventDetails.getTitle());
            event.setDescription(eventDetails.getDescription());
            event.setCategory(eventDetails.getCategory());
            event.setLocation(eventDetails.getLocation());
            event.setDate(eventDetails.getDate());
            event.setCapacity(eventDetails.getCapacity());
            // on ne change pas createdBy
            return repo.save(event);
        }).orElse(null);
    }

    // Supprimer un événement
    public boolean delete(Integer id) {
        return repo.findById(id).map(event -> {
            repo.delete(event);
            return true;
        }).orElse(false);
    }

    // Récupérer tous les événements d’une catégorie
    public List<Event> getByCategory(String category) {
        return repo.findAll().stream()
                .filter(event -> event.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    // Récupérer tous les événements créés par un utilisateur PRO
    public List<Event> getByCreator(Integer proUserId) {
        UserDto userDto = userClient.getUserById(proUserId);
        if (userDto != null && userDto.getRole() == UserDto.Role.PRO) {
            return repo.findAll().stream()
                    .filter(event -> event.getCreatedBy().equals(proUserId))
                    .toList();
        }
        return List.of(); // aucun résultat si l'utilisateur n'est pas PRO
    }
}
