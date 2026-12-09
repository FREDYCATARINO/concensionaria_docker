package com.concesionaria.backend.controller;

import com.concesionaria.backend.entity.Brand;
import com.concesionaria.backend.repository.BrandRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/brand")
@RequiredArgsConstructor
public class BrandController {

    private final BrandRepository brandRepository;

    @GetMapping
    public List<Brand> findAll() {
        return brandRepository.findAll();
    }
}