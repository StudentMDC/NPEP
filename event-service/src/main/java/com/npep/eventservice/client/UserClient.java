package com.npep.eventservice.client;

import com.npep.eventservice.dto.UserDto;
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
    public UserDto getUserById(Integer id) {
        try {
            return restTemplate.getForObject(USER_SERVICE_URL + id,
                    UserDto.class);
        } catch (Exception e) {
            System.out.println("Erreur : evenement introuvable -> " + id);
            return null;
        }
    }


}
