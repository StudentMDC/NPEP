package com.npep.registrationservice.model;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class User {
    private Integer id;
    private String name;
    private String email;
    private Role role;  // SIMPLE ou PRO
    private List<String> interests;
    private String region;
    public enum Role {
        SIMPLE,
        PRO
    }
}
