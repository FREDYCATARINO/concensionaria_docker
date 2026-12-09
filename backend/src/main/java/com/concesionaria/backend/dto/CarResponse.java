package com.concesionaria.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class CarResponse {

    private Long id;
    private String inventoryNumber;
    private Long incremental;

    private String brand;
    private String model;
    private String version;

    private Long versionId;
    private Integer year;
    private String type;

}
