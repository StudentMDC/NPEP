package com.npep.registrationservice.client;

import com.npep.registrationservice.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserClient {

    private final RestTemplate restTemplate;

    @Value("${user.service.url}")
    private String USER_SERVICE_URL;

    public UserClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public User getUserById(Integer id) {
        try {
            return restTemplate.getForObject(USER_SERVICE_URL + id, User.class);
        } catch (Exception e) {
            System.out.println("Erreur : user introuvable -> " + id);
            return null;
        }
    }
}