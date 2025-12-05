package com.npep.eventservice.model;

import lombok.Data;

import java.util.List;

@Data
public class User {
    private Integer id;
    private String name;
    private String email;
    private Role role;
    private List<String> interests;
    private String region;
    public enum Role {
        SIMPLE,
        PRO
    }
}
