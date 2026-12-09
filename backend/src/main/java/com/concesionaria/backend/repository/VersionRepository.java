package com.concesionaria.backend.repository;

import com.concesionaria.backend.entity.Version;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VersionRepository extends JpaRepository<Version, Long> {
}
