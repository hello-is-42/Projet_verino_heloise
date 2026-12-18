package org.formation.proxibanquesi.repository;

import org.formation.proxibanquesi.entity.CompteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository
        extends JpaRepository<CompteEntity, Long> {
}