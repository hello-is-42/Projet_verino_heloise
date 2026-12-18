package org.formation.proxibanquesi.service;

import org.formation.proxibanquesi.entity.ClientEntity;
import org.formation.proxibanquesi.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    public ClientEntity creerClient(ClientEntity client) {
        return clientRepository.save(client);
    }
}
