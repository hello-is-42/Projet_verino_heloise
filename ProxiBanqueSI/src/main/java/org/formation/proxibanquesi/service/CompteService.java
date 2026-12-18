package org.formation.proxibanquesi.service;

import org.formation.proxibanquesi.entity.CompteEntity;
import org.formation.proxibanquesi.entity.CompteCourantEntity;
import org.formation.proxibanquesi.repository.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CompteService {

    private final CompteRepository compteRepository;

    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    public List<CompteEntity> recupererTousLesComptes() {
        return compteRepository.findAll();
    }

    public CompteEntity rechercherCompte(Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte introuvable"));
    }

    public CompteEntity sauvegarderCompte(CompteEntity compte) {
        return compteRepository.save(compte);
    }

    public void supprimerCompte(Long id) {
        compteRepository.delete(rechercherCompte(id));
    }

    // Effectuer un virement entre deux comptes
    @Transactional
    public void effectuerVirement(Long idSource, Long idDestination, double montant) {

        if (montant <= 0) {
            throw new RuntimeException("Le montant doit être positif");
        }

        if (idSource.equals(idDestination)) {
            throw new RuntimeException("Les deux comptes doivent être différents");
        }

        CompteEntity source = rechercherCompte(idSource);
        CompteEntity destination = rechercherCompte(idDestination);

        double soldeMinimum = 0;

        if (source instanceof CompteCourantEntity) {
            CompteCourantEntity compteCourant = (CompteCourantEntity) source;
            soldeMinimum = -compteCourant.getDecouvertAutorise();
        }

        if (source.getSolde() - montant < soldeMinimum) {
            throw new RuntimeException("Solde insuffisant");
        }

        source.setSolde(source.getSolde() - montant);
        destination.setSolde(destination.getSolde() + montant);

        compteRepository.save(source);
        compteRepository.save(destination);
    }
}