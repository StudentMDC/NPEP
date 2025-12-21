package com.npep.notificationservice.dto;

import lombok.Data;

@Data
public class UserDto {
    private Integer id;
    private String name;
    private String email;
    private String role; // SIMPLE ou PRO
}
