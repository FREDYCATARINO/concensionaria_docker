package com.concesionaria.backend.repository;

import com.concesionaria.backend.entity.Model;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModelRepository extends JpaRepository<Model, Long> {
}
