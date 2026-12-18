package org.formation.proxibanquesi.repository;

import org.formation.proxibanquesi.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository
        extends JpaRepository<ClientEntity, Long> {
}
