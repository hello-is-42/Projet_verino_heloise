package org.formation.proxibanquesi.service;

import org.formation.proxibanquesi.entity.ClientEntity;
import org.formation.proxibanquesi.entity.CarteBancaireEntity;
import org.formation.proxibanquesi.repository.ClientRepository;
import org.formation.proxibanquesi.repository.CarteBancaireRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final CarteBancaireRepository carteBancaireRepository;

    public ClientService(ClientRepository clientRepository,
                         CarteBancaireRepository carteBancaireRepository) {
        this.clientRepository = clientRepository;
        this.carteBancaireRepository = carteBancaireRepository;
    }

    // Ajouter ou modifier un client
    public ClientEntity sauvegarderClient(ClientEntity client) {
        return clientRepository.save(client);
    }

    public ClientEntity modifierClient(Long id, ClientEntity nouvellesDonnees) {

        ClientEntity client = rechercherClient(id);

        client.setNom(nouvellesDonnees.getNom());
        client.setPrenom(nouvellesDonnees.getPrenom());
        client.setAdresse(nouvellesDonnees.getAdresse());
        client.setCodePostal(nouvellesDonnees.getCodePostal());
        client.setVille(nouvellesDonnees.getVille());
        client.setTelephone(nouvellesDonnees.getTelephone());
        client.setType(nouvellesDonnees.getType());

        return clientRepository.save(client);
    }

    // Récupérer tous les clients
    public List<ClientEntity> recupererTousLesClients() {
        return clientRepository.findAll();
    }

    // Rechercher un client par son identifiant
    public ClientEntity rechercherClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
    }

    // Supprimer un client et désactiver ses cartes
    @Transactional
    public void supprimerClient(Long id) {
        ClientEntity client = rechercherClient(id);

        for (CarteBancaireEntity carte : client.getCartes()) {
            carte.setActive(false);
            carte.setClient(null);
            carteBancaireRepository.save(carte);
        }

        clientRepository.delete(client);
    }
}