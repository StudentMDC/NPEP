package com.npep.notificationservice.model;

import lombok.Data;

@Data
public class User {
    private Integer id;
    private String name;
    private String email;
    private String role; // SIMPLE ou PRO
}
