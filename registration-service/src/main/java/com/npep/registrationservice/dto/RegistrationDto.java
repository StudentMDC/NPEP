package com.npep.registrationservice.dto;

import lombok.Data;

@Data
public class RegistrationDto {
    private Integer id;
    private Integer userId;
    private Integer eventId;
    private String ticketUrl;
    public enum status {
        PENDING,
        CONFIRMED,
        CANCELLED
    }
}
