package org.formation.proxibanquesi.service;

import org.formation.proxibanquesi.entity.CarteBancaireEntity;
import org.formation.proxibanquesi.repository.CarteBancaireRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarteBancaireService {

    private final CarteBancaireRepository carteRepository;

    public CarteBancaireService(CarteBancaireRepository carteRepository) {
        this.carteRepository = carteRepository;
    }

    public List<CarteBancaireEntity> recupererToutesLesCartes() {
        return carteRepository.findAll();
    }

    public CarteBancaireEntity rechercherCarte(Long id) {
        return carteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carte introuvable"));
    }

    public CarteBancaireEntity sauvegarderCarte(CarteBancaireEntity carte) {
        return carteRepository.save(carte);
    }

    public void desactiverCarte(Long id) {
        CarteBancaireEntity carte = rechercherCarte(id);
        carte.setActive(false);
        carteRepository.save(carte);
    }

    public void activerCarte(Long id) {
        CarteBancaireEntity carte = rechercherCarte(id);
        carte.setActive(true);
        carteRepository.save(carte);
    }
}