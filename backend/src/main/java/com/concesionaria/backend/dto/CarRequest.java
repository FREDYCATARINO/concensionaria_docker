package com.concesionaria.backend.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarRequest {

    private Long id;
    private Long versionId;
    private Integer year;
    private String type;
}
