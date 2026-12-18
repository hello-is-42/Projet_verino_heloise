package org.formation.proxibanquesi.controller;

import org.formation.proxibanquesi.entity.ClientEntity;
import org.formation.proxibanquesi.service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public List<ClientEntity> getAllClients() {
        return clientService.recupererTousLesClients();
    }

    @GetMapping("/{id}")
    public ClientEntity getClient(@PathVariable Long id) {
        return clientService.rechercherClient(id);
    }

    @PostMapping
    public ClientEntity ajouterClient(@RequestBody ClientEntity client) {
        return clientService.sauvegarderClient(client);
    }

    @PutMapping("/{id}")
    public ClientEntity modifierClient(
            @PathVariable Long id,
            @RequestBody ClientEntity client) {

        return clientService.modifierClient(id, client);
    }

    @DeleteMapping("/{id}")
    public void supprimerClient(@PathVariable Long id) {
        clientService.supprimerClient(id);
    }
}