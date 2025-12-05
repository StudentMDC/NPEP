package com.npep.registrationservice.client;

import com.npep.registrationservice.model.Event;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;

@Service
public class EventClient {
    private final RestTemplate restTemplate;

    @Value("${event.service.url}")
    private String EVENT_SERVICE_URL;

    public EventClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Event getEventById(Integer id) {
        try {
            return restTemplate.getForObject(EVENT_SERVICE_URL + id, Event.class);
        } catch (Exception e) {
            System.out.println("Erreur : evenement introuvable -> " + id);
            return null;
        }
    }
}
