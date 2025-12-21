package com.npep.notificationservice.dto;

import lombok.Data;

@Data
public class RegistrationDto {
    private Integer id;
    private Integer userId;
    private Integer eventId;
    private String ticketUrl;
}