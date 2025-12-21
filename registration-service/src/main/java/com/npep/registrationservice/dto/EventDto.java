package com.npep.registrationservice.dto;

import lombok.Data;

import java.util.Date;

@Data
public class EventDto {
    private Integer id;
    private String title;
    private String description;
    private String category; // formation, job fair, conférence…
    private Integer createdBy; // ID utilisateur PRO
    private String location;
    private String date;
    private Integer capacity;
    private Integer registred;
    private Double price;
    private String image;
    private Date createdAt;
    private Date updatedAt;
}
