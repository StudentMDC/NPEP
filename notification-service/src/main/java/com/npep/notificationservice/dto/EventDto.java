package com.npep.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventDto {
    private Integer id;
    private String title;
    private String description;
    private String date;
    private String location;
    private String category;
    private Integer capacity;
    private Integer registred;
    private Double price;
    private String image;
}
