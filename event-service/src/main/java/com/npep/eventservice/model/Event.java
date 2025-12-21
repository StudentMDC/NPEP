package com.npep.eventservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

