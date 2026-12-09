package com.concesionaria.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cars")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String inventoryNumber;

    @Column(unique = true)
    private Long incremental;

    @Column(nullable = false)
    private Integer year;

    @Column(nullable = false)
    private String type;

    @ManyToOne
    @JoinColumn(name= "version_id", nullable = false)
    private Version version;
}
