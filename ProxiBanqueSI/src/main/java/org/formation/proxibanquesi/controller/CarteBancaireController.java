package org.formation.proxibanquesi.controller;

import org.formation.proxibanquesi.entity.CarteBancaireEntity;
import org.formation.proxibanquesi.service.CarteBancaireService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cartes")
public class CarteBancaireController {

    private final CarteBancaireService carteService;

    public CarteBancaireController(CarteBancaireService carteService) {
        this.carteService = carteService;
    }

    @GetMapping
    public List<CarteBancaireEntity> getAllCartes() {
        return carteService.recupererToutesLesCartes();
    }

    @PostMapping
    public CarteBancaireEntity ajouterCarte(@RequestBody CarteBancaireEntity carte) {
        return carteService.sauvegarderCarte(carte);
    }

    @PutMapping("/{id}/desactiver")
    public void desactiverCarte(@PathVariable Long id) {
        carteService.desactiverCarte(id);
    }

    @PutMapping("/{id}/activer")
    public void activerCarte(@PathVariable Long id) {
        carteService.activerCarte(id);
    }
}