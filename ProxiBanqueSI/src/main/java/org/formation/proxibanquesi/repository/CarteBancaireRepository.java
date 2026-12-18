package org.formation.proxibanquesi.repository;

import org.formation.proxibanquesi.entity.CarteBancaireEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarteBancaireRepository
        extends JpaRepository<CarteBancaireEntity, Long> {
}